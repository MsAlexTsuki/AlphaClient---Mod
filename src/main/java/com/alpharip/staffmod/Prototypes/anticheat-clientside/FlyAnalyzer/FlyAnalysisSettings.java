package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

/** Resource limits for optional review; recording through the legacy API remains unrestricted. */
public final class FlyAnalysisSettings {
    public static final int DEFAULT_MAX_OBSERVATIONS = 10000;
    private final int maximumObservations;

    public FlyAnalysisSettings() { this(DEFAULT_MAX_OBSERVATIONS); }
    public FlyAnalysisSettings(int maximumObservations) {
        this.maximumObservations = maximumObservations;
    }
    public int getMaximumObservations() { return maximumObservations; }
}
