package com.alpharip.staffmod.staffops.ideas;

/** Controls resource limits for descriptive analysis only. */
public final class InteractionAnalysisSettings {
    public static final int DEFAULT_MAX_INTERACTIONS = 10000;
    private final int maximumInteractions;

    public InteractionAnalysisSettings() {
        this(DEFAULT_MAX_INTERACTIONS);
    }

    public InteractionAnalysisSettings(int maximumInteractions) {
        this.maximumInteractions = maximumInteractions;
    }

    public int getMaximumInteractions() {
        return maximumInteractions;
    }
}
