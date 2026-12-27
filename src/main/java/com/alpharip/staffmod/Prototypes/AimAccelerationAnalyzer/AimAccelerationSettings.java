package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

/** Immutable limits and detection settings for the local analysis service. */
public final class AimAccelerationSettings {
    private final boolean enabled;
    private final int maximumSamples;
    private final int windowSize;
    private final double suddenChangeThreshold;
    public AimAccelerationSettings(boolean enabled, int maximumSamples, int windowSize, double suddenChangeThreshold) {
        if (maximumSamples < 1 || windowSize < 1 || windowSize > maximumSamples
                || Double.isNaN(suddenChangeThreshold) || Double.isInfinite(suddenChangeThreshold)
                || suddenChangeThreshold < 0.0D) {
            throw new IllegalArgumentException("Invalid aim acceleration settings");
        }
        this.enabled = enabled; this.maximumSamples = maximumSamples;
        this.windowSize = windowSize; this.suddenChangeThreshold = suddenChangeThreshold;
    }
    public static AimAccelerationSettings defaults() { return new AimAccelerationSettings(true, 1000, 50, 1.0D); }
    public boolean isEnabled() { return enabled; }
    public int getMaximumSamples() { return maximumSamples; }
    public int getWindowSize() { return windowSize; }
    public double getSuddenChangeThreshold() { return suddenChangeThreshold; }
}
