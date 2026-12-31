package com.alpharip.staffmod.staffops.ideas;

/** Bounds the amount of data accepted by one analysis run. */
public final class TeleportMovementSettings {
    private final int maximumSamples;

    public TeleportMovementSettings(int maximumSamples) {
        this.maximumSamples = maximumSamples;
    }

    public int getMaximumSamples() {
        return maximumSamples;
    }
}
