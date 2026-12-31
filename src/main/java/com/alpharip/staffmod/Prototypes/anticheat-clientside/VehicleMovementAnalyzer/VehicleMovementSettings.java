package com.alpharip.staffmod.staffops.ideas;

/** Per-run input bound; deliberately contains no vehicle-specific threshold. */
public final class VehicleMovementSettings {
    private final int maximumSamples;

    public VehicleMovementSettings(int maximumSamples) {
        this.maximumSamples = maximumSamples;
    }

    public int getMaximumSamples() { return maximumSamples; }
}
