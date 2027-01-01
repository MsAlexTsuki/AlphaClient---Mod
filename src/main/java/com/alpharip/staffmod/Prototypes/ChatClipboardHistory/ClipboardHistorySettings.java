package com.alpharip.staffmod.chatclipboardhistory;

/** Immutable limits and privacy options for local clipboard-history handling. */
public final class ClipboardHistorySettings {
    private final boolean enabled;
    private final boolean trimWhitespace;
    private final boolean deduplicateConsecutive;
    private final boolean redactSensitiveValues;
    private final boolean retainSourceLabels;
    private final int maximumEntries;
    private final int maximumCharactersPerEntry;
    private final int maximumSearchResults;

    public ClipboardHistorySettings(boolean enabled, boolean trimWhitespace,
            boolean deduplicateConsecutive, boolean redactSensitiveValues,
            boolean retainSourceLabels, int maximumEntries,
            int maximumCharactersPerEntry, int maximumSearchResults) {
        this.enabled = enabled;
        this.trimWhitespace = trimWhitespace;
        this.deduplicateConsecutive = deduplicateConsecutive;
        this.redactSensitiveValues = redactSensitiveValues;
        this.retainSourceLabels = retainSourceLabels;
        this.maximumEntries = maximumEntries;
        this.maximumCharactersPerEntry = maximumCharactersPerEntry;
        this.maximumSearchResults = maximumSearchResults;
    }

    public static ClipboardHistorySettings defaults() {
        return new ClipboardHistorySettings(true, true, true, true, false,
            250, 12000, 100);
    }

    public boolean isEnabled() { return enabled; }
    public boolean isTrimWhitespace() { return trimWhitespace; }
    public boolean isDeduplicateConsecutive() { return deduplicateConsecutive; }
    public boolean isRedactSensitiveValues() { return redactSensitiveValues; }
    public boolean isRetainSourceLabels() { return retainSourceLabels; }
    public int getMaximumEntries() { return maximumEntries; }
    public int getMaximumCharactersPerEntry() { return maximumCharactersPerEntry; }
    public int getMaximumSearchResults() { return maximumSearchResults; }
}
