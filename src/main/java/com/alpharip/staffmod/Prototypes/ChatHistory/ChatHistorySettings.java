package com.alpharip.staffmod.chathistory;

/** Immutable retention and capture settings. */
public final class ChatHistorySettings {
    private final boolean enabled;
    private final int maximumEntries;
    private final int maximumTextLength;
    private final boolean retainSource;
    private final boolean suppressConsecutiveDuplicates;

    public ChatHistorySettings(boolean enabled, int maximumEntries, int maximumTextLength,
                               boolean retainSource, boolean suppressConsecutiveDuplicates) {
        this.enabled = enabled;
        this.maximumEntries = maximumEntries;
        this.maximumTextLength = maximumTextLength;
        this.retainSource = retainSource;
        this.suppressConsecutiveDuplicates = suppressConsecutiveDuplicates;
    }

    public static ChatHistorySettings defaults() {
        return new ChatHistorySettings(true, 5000, 12000, true, false);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumEntries() { return maximumEntries; }
    public int getMaximumTextLength() { return maximumTextLength; }
    public boolean isRetainSource() { return retainSource; }
    public boolean isSuppressConsecutiveDuplicates() { return suppressConsecutiveDuplicates; }

    public ChatHistorySettings withEnabled(boolean value) {
        return new ChatHistorySettings(value, maximumEntries, maximumTextLength, retainSource, suppressConsecutiveDuplicates);
    }
}