package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

/** Configures structural analysis limits; it does not define a fast-break threshold. */
public final class FastBreakAnalysisSettings {
    private final int maximumSamples;

    public FastBreakAnalysisSettings(int maximumSamples) {
        this.maximumSamples = maximumSamples;
    }

    public static FastBreakAnalysisSettings defaults() {
        return new FastBreakAnalysisSettings(10000);
    }

    public int getMaximumSamples() { return maximumSamples; }
}
