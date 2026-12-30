package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

/** Resource settings for optional analysis; the legacy recording API remains uncapped. */
public final class GroundMovementAnalysisSettings {
    public static final int DEFAULT_MAX_OBSERVATIONS = 10000;
    private final int maximumObservations;

    public GroundMovementAnalysisSettings() { this(DEFAULT_MAX_OBSERVATIONS); }
    public GroundMovementAnalysisSettings(int maximumObservations) {
        this.maximumObservations = maximumObservations;
    }
    public int getMaximumObservations() { return maximumObservations; }
}
