package com.alpharip.staffmod.staffops.ideas;

/** Bounds analysis input; intentionally defines no legitimate velocity threshold. */
public final class VelocityAnalysisSettings {
    private final int maximumObservations;

    public VelocityAnalysisSettings(int maximumObservations) {
        this.maximumObservations = maximumObservations;
    }
    public int getMaximumObservations() { return maximumObservations; }
}
