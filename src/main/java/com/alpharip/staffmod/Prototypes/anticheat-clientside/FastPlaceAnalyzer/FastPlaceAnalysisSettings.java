package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

/** Configures review resource limits, not gameplay or detection thresholds. */
public final class FastPlaceAnalysisSettings {
    private final int maximumTimestamps;

    public FastPlaceAnalysisSettings(int maximumTimestamps) {
        this.maximumTimestamps = maximumTimestamps;
    }

    public static FastPlaceAnalysisSettings defaults() {
        return new FastPlaceAnalysisSettings(10000);
    }

    public int getMaximumTimestamps() { return maximumTimestamps; }
}
