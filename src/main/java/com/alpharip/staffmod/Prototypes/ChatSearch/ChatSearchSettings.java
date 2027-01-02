package com.alpharip.staffmod.chatsearch;

public final class ChatSearchSettings {
    private final boolean enabled;
    private final int maxEntries;
    private final int maxQueryLength;
    private final int maxTerms;
    private final int maxResults;
    private final boolean caseSensitive;

    public ChatSearchSettings(boolean enabled, int maxEntries, int maxQueryLength,
                              int maxTerms, int maxResults, boolean caseSensitive) {
        this.enabled = enabled;
        this.maxEntries = maxEntries;
        this.maxQueryLength = maxQueryLength;
        this.maxTerms = maxTerms;
        this.maxResults = maxResults;
        this.caseSensitive = caseSensitive;
    }

    public static ChatSearchSettings defaults() {
        return new ChatSearchSettings(true, 5000, 512, 16, 250, false);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaxEntries() { return maxEntries; }
    public int getMaxQueryLength() { return maxQueryLength; }
    public int getMaxTerms() { return maxTerms; }
    public int getMaxResults() { return maxResults; }
    public boolean isCaseSensitive() { return caseSensitive; }
}