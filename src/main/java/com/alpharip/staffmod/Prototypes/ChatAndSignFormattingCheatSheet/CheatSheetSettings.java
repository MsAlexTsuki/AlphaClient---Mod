package com.alpharip.staffmod.staffops.ideas;

/** Immutable display and parsing preferences for the cheat sheet. */
public final class CheatSheetSettings {
    private final boolean enabled;
    private final boolean allowAmpersandPrefix;
    private final boolean showExamples;
    private final int maximumInputLength;

    public CheatSheetSettings(boolean enabled, boolean allowAmpersandPrefix,
                              boolean showExamples, int maximumInputLength) {
        if (maximumInputLength < 1) throw new IllegalArgumentException("maximumInputLength must be positive");
        this.enabled = enabled;
        this.allowAmpersandPrefix = allowAmpersandPrefix;
        this.showExamples = showExamples;
        this.maximumInputLength = maximumInputLength;
    }

    public static CheatSheetSettings defaults() {
        return new CheatSheetSettings(true, false, true, 2048);
    }

    public boolean isEnabled() { return enabled; }
    public boolean isAllowAmpersandPrefix() { return allowAmpersandPrefix; }
    public boolean isShowExamples() { return showExamples; }
    public int getMaximumInputLength() { return maximumInputLength; }
}
