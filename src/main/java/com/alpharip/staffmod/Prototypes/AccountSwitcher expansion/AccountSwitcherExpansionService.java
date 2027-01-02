package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.List;

/**
 * Adds organization and audit metadata around the existing launcher-owned account switch.
 * This service never authenticates, stores credentials, or changes the Minecraft session.
 */
public final class AccountSwitcherExpansionService {
    private final AccountMetadataRepository metadata;
    private final AccountActivityRepository activity;
    private final AccountSwitcherExpansionSettingsValidator settingsValidator =
            new AccountSwitcherExpansionSettingsValidator();
    private final AccountSwitcherCatalog catalog = new AccountSwitcherCatalog();
    private AccountSwitcherExpansionSettings settings;
    private long nextEventId = 1L;

    public AccountSwitcherExpansionService(AccountSwitcherExpansionSettings settings,
            AccountMetadataRepository metadata, AccountActivityRepository activity) {
        if (metadata == null || activity == null) throw new IllegalArgumentException("Repositories are required.");
        AccountSwitcherExpansionSettingsValidation validation = settingsValidator.validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        this.settings = settings;
        this.metadata = metadata;
        this.activity = activity;
    }

    public synchronized AccountSwitcherExpansionResult updateDetails(String key, String alias,
            String group, String note, List<String> tags) {
        if (!enabled()) return result(AccountSwitcherExpansionResultCode.DISABLED, "Expansion is disabled.", key);
        String error = validateDetails(key, alias, group, note, tags);
        if (error != null) return result(AccountSwitcherExpansionResultCode.INVALID_INPUT, error, key);
        AccountMetadata old = metadata.get(key);
        if (old == null && metadata.size() >= settings.getMaximumAccounts()) {
            return result(AccountSwitcherExpansionResultCode.CAPACITY_REACHED, "Metadata capacity reached.", key);
        }
        AccountMetadata base = old == null ? AccountMetadata.empty(key) : old;
        metadata.put(base.withDetails(alias, group, note, tags));
        record(key, AccountActivityType.METADATA_UPDATED, System.currentTimeMillis(), "Account details updated.");
        return result(AccountSwitcherExpansionResultCode.UPDATED, "Account metadata updated.", key);
    }

    public synchronized AccountSwitcherExpansionResult setFlags(String key, boolean favorite,
            boolean hidden, boolean pinned, long timestamp) {
        if (!enabled()) return result(AccountSwitcherExpansionResultCode.DISABLED, "Expansion is disabled.", key);
        if (!validKey(key) || timestamp < 0) return result(AccountSwitcherExpansionResultCode.INVALID_INPUT, "Invalid account key or timestamp.", key);
        AccountMetadata old = metadata.get(key);
        if (old == null && metadata.size() >= settings.getMaximumAccounts()) {
            return result(AccountSwitcherExpansionResultCode.CAPACITY_REACHED, "Metadata capacity reached.", key);
        }
        AccountMetadata base = old == null ? AccountMetadata.empty(key) : old;
        metadata.put(base.withFlags(favorite, hidden, pinned));
        record(key, AccountActivityType.FAVORITE_CHANGED, timestamp, "Favorite/hidden/pinned preferences updated.");
        return result(AccountSwitcherExpansionResultCode.UPDATED, "Account preferences updated.", key);
    }

    /** Call only after AccountInfoGui's existing launcher switch request has returned. */
    public synchronized AccountSwitcherExpansionResult recordSwitchOutcome(String key,
            boolean success, long timestamp, String safeDetail) {
        if (!enabled()) return result(AccountSwitcherExpansionResultCode.DISABLED, "Expansion is disabled.", key);
        if (!validKey(key) || timestamp < 0) return result(AccountSwitcherExpansionResultCode.INVALID_INPUT, "Invalid account key or timestamp.", key);
        AccountMetadata old = metadata.get(key);
        if (old == null && metadata.size() >= settings.getMaximumAccounts()) {
            return result(AccountSwitcherExpansionResultCode.CAPACITY_REACHED, "Metadata capacity reached.", key);
        }
        AccountMetadata base = old == null ? AccountMetadata.empty(key) : old;
        metadata.put(base.withSwitchOutcome(success, timestamp));
        record(key, success ? AccountActivityType.SWITCH_SUCCEEDED : AccountActivityType.SWITCH_FAILED,
                timestamp, safeDetail == null ? "" : safeDetail);
        return result(AccountSwitcherExpansionResultCode.RECORDED,
                success ? "Successful switch recorded." : "Failed switch recorded.", key);
    }

    public synchronized AccountSwitcherExpansionResult removeMetadata(String key) {
        if (!validKey(key)) return result(AccountSwitcherExpansionResultCode.INVALID_INPUT, "Invalid account key.", key);
        if (!metadata.remove(key)) return result(AccountSwitcherExpansionResultCode.NOT_FOUND, "Metadata not found.", key);
        record(key, AccountActivityType.METADATA_UPDATED, System.currentTimeMillis(), "Account metadata removed.");
        return result(AccountSwitcherExpansionResultCode.REMOVED, "Metadata removed; launcher account was not deleted.", key);
    }

    public synchronized List<AccountSwitcherCatalogEntry> catalog(List<AccountReference> liveAccounts,
            AccountSwitcherSortMode sort, String query, boolean includeHidden) {
        return catalog.build(liveAccounts, metadata, settings, sort, query, includeHidden);
    }

    public synchronized List<AccountActivityEvent> history(AccountSwitcherHistoryQuery query) {
        return new AccountSwitcherHistoryService(activity).search(query);
    }

    public synchronized String exportMetadata() {
        return new AccountSwitcherExportFormatter().format(metadata.getAll());
    }

    /** Validates the complete import before changing the metadata repository. */
    public synchronized AccountSwitcherExpansionResult importMetadata(String text) {
        if (!enabled()) return result(AccountSwitcherExpansionResultCode.DISABLED, "Expansion is disabled.", "");
        final List<AccountMetadata> imported;
        try {
            imported = new AccountSwitcherMetadataCodec().parse(text, settings.getMaximumAccounts());
        } catch (IllegalArgumentException exception) {
            return result(AccountSwitcherExpansionResultCode.INVALID_INPUT, exception.getMessage(), "");
        }
        java.util.Set<String> keys = new java.util.HashSet<String>();
        int newEntries = 0;
        for (AccountMetadata item : imported) {
            if (!keys.add(item.getAccountKey())) {
                return result(AccountSwitcherExpansionResultCode.INVALID_INPUT,
                        "Import contains duplicate account keys.", item.getAccountKey());
            }
            if (item.getAlias().length() > settings.getMaximumAliasLength()
                    || item.getGroup().length() > settings.getMaximumAliasLength()) {
                return result(AccountSwitcherExpansionResultCode.INVALID_INPUT,
                        "An imported alias or group is too long.", item.getAccountKey());
            }
            if (metadata.get(item.getAccountKey()) == null) newEntries++;
        }
        if (metadata.size() + newEntries > settings.getMaximumAccounts()) {
            return result(AccountSwitcherExpansionResultCode.CAPACITY_REACHED,
                    "Metadata capacity would be exceeded.", "");
        }
        for (AccountMetadata item : imported) metadata.put(item);
        return result(AccountSwitcherExpansionResultCode.RECORDED,
                "Imported " + imported.size() + " metadata entries.", "");
    }

    public synchronized AccountSwitcherExpansionSnapshot snapshot() {
        return new AccountSwitcherExpansionSnapshot(settings, metadata.getAll(), activity.getAll());
    }

    public synchronized void updateSettings(AccountSwitcherExpansionSettings next) {
        AccountSwitcherExpansionSettingsValidation validation = settingsValidator.validate(next);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        settings = next;
    }

    private boolean enabled() { return settings.isEnabled(); }
    private boolean validKey(String key) { return key != null && !key.trim().isEmpty(); }
    private String validateDetails(String key, String alias, String group, String note, List<String> tags) {
        if (!validKey(key)) return "Account key is required.";
        if (alias != null && alias.length() > settings.getMaximumAliasLength()) return "Alias is too long.";
        if (group != null && group.length() > settings.getMaximumAliasLength()) return "Group name is too long.";
        if (note != null && note.length() > settings.getMaximumNoteLength()) return "Note is too long.";
        if (tags != null && tags.size() > settings.getMaximumTagsPerAccount()) return "Too many tags.";
        if (tags != null) {
            for (String tag : tags) if (tag == null || tag.trim().isEmpty()
                    || tag.length() > settings.getMaximumAliasLength()) return "A tag is empty or too long.";
        }
        return null;
    }
    private void record(String key, AccountActivityType type, long timestamp, String detail) {
        if (nextEventId == Long.MAX_VALUE) throw new IllegalStateException("Activity event ID capacity reached.");
        activity.append(new AccountActivityEvent(nextEventId++, key, type, timestamp, detail),
                settings.getMaximumHistory());
    }
    private AccountSwitcherExpansionResult result(AccountSwitcherExpansionResultCode code,
            String message, String key) {
        return new AccountSwitcherExpansionResult(code, message, key);
    }
}
