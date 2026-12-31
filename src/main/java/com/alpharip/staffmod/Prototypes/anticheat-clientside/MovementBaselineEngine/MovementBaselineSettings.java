package com.alpharip.staffmod.staffops.ideas;

/** Analysis-only limits; the original collector remains unbounded. */
public final class MovementBaselineSettings {
    private final int maximumSamples;

    public MovementBaselineSettings() { this(10000); }

    public MovementBaselineSettings(int maximumSamples) {
        this.maximumSamples = maximumSamples;
    }

    public int getMaximumSamples() { return maximumSamples; }
}
