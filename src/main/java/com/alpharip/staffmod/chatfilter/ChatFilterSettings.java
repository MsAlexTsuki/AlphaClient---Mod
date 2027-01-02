package com.alpharip.staffmod.chatfilter;

/** Immutable global limits and enable state for a filter service instance. */
public final class ChatFilterSettings {
    private final boolean enabled;
    private final int maximumRules;
    private final int maximumInputLength;
    private final int maximumPatternLength;

    public ChatFilterSettings(boolean enabled, int maximumRules,
                              int maximumInputLength, int maximumPatternLength) {
        this.enabled = enabled;
        this.maximumRules = maximumRules;
        this.maximumInputLength = maximumInputLength;
        this.maximumPatternLength = maximumPatternLength;
    }

    public static ChatFilterSettings defaults() {
        return new ChatFilterSettings(true, 500, 12000, 512);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumRules() { return maximumRules; }
    public int getMaximumInputLength() { return maximumInputLength; }
    public int getMaximumPatternLength() { return maximumPatternLength; }
}
