package com.alpharip.staffmod.accountswitchexpansion;

import java.util.List;

/** UI-neutral facade for a future expansion panel beside the existing account list. */
public final class AccountSwitcherExpansionController {
    private final AccountSwitcherExpansionService service;
    public AccountSwitcherExpansionController(AccountSwitcherExpansionService service) {
        if (service == null) throw new IllegalArgumentException("Service is required.");
        this.service = service;
    }
    public AccountSwitcherExpansionResult updateDetails(String key, String alias, String group,
            String note, List<String> tags) {
        return service.updateDetails(key, alias, group, note, tags);
    }
    public AccountSwitcherExpansionResult setFlags(String key, boolean favorite,
            boolean hidden, boolean pinned, long timestamp) {
        return service.setFlags(key, favorite, hidden, pinned, timestamp);
    }
    public AccountSwitcherExpansionResult recordSwitchOutcome(String key, boolean success,
            long timestamp, String safeDetail) {
        return service.recordSwitchOutcome(key, success, timestamp, safeDetail);
    }
    public AccountSwitcherExpansionResult removeMetadata(String key) {
        return service.removeMetadata(key);
    }
    public List<AccountSwitcherCatalogEntry> catalog(List<AccountReference> accounts,
            AccountSwitcherSortMode sort, String query, boolean includeHidden) {
        return service.catalog(accounts, sort, query, includeHidden);
    }
    public List<AccountActivityEvent> history(AccountSwitcherHistoryQuery query) {
        return service.history(query);
    }
    public String exportMetadata() { return service.exportMetadata(); }
    public AccountSwitcherExpansionResult importMetadata(String text) {
        return service.importMetadata(text);
    }
    public AccountSwitcherExpansionSnapshot snapshot() { return service.snapshot(); }
}
