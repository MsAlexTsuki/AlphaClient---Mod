package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** User-managed metadata; deliberately contains no credentials or email address. */
public final class AccountMetadata {
    private final String accountKey;
    private final String alias;
    private final String group;
    private final boolean favorite;
    private final boolean hidden;
    private final boolean pinned;
    private final long lastUsedAt;
    private final int successfulSwitches;
    private final int failedSwitches;
    private final String note;
    private final List<String> tags;

    public AccountMetadata(String accountKey, String alias, String group, boolean favorite,
            boolean hidden, boolean pinned, long lastUsedAt, int successfulSwitches,
            int failedSwitches, String note, List<String> tags) {
        if (accountKey == null || accountKey.trim().isEmpty() || lastUsedAt < 0
                || successfulSwitches < 0 || failedSwitches < 0) {
            throw new IllegalArgumentException("Invalid account metadata identity or counters.");
        }
        this.accountKey = accountKey;
        this.alias = clean(alias);
        this.group = clean(group);
        this.favorite = favorite;
        this.hidden = hidden;
        this.pinned = pinned;
        this.lastUsedAt = lastUsedAt;
        this.successfulSwitches = successfulSwitches;
        this.failedSwitches = failedSwitches;
        this.note = clean(note);
        this.tags = Collections.unmodifiableList(new ArrayList<String>(
                tags == null ? Collections.<String>emptyList() : tags));
    }

    public static AccountMetadata empty(String key) {
        return new AccountMetadata(key, "", "", false, false, false, 0, 0, 0, "",
                Collections.<String>emptyList());
    }

    private static String clean(String value) { return value == null ? "" : value.trim(); }
    public String getAccountKey() { return accountKey; }
    public String getAlias() { return alias; }
    public String getGroup() { return group; }
    public boolean isFavorite() { return favorite; }
    public boolean isHidden() { return hidden; }
    public boolean isPinned() { return pinned; }
    public long getLastUsedAt() { return lastUsedAt; }
    public int getSuccessfulSwitches() { return successfulSwitches; }
    public int getFailedSwitches() { return failedSwitches; }
    public String getNote() { return note; }
    public List<String> getTags() { return tags; }
    public String getDisplayLabel(String fallback) { return alias.isEmpty() ? fallback : alias; }

    public AccountMetadata withDetails(String nextAlias, String nextGroup, String nextNote,
            List<String> nextTags) {
        return new AccountMetadata(accountKey, nextAlias, nextGroup, favorite, hidden, pinned,
                lastUsedAt, successfulSwitches, failedSwitches, nextNote, nextTags);
    }

    public AccountMetadata withFlags(boolean nextFavorite, boolean nextHidden, boolean nextPinned) {
        return new AccountMetadata(accountKey, alias, group, nextFavorite, nextHidden, nextPinned,
                lastUsedAt, successfulSwitches, failedSwitches, note, tags);
    }

    public AccountMetadata withSwitchOutcome(boolean success, long timestamp) {
        return new AccountMetadata(accountKey, alias, group, favorite, hidden, pinned, timestamp,
                successfulSwitches + (success ? 1 : 0),
                failedSwitches + (success ? 0 : 1), note, tags);
    }
}
