package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Immutable limits and optional thresholds. A threshold of zero disables that anomaly check. */
public final class AimAnalysisSettings {
    private final boolean enabled;
    private final int maxSamples;
    private final int windowSize;
    private final double maxAngularSpeed;
    private final double maxAngularAcceleration;

    public AimAnalysisSettings() { this(true, 4096, 120, 0.0D, 0.0D); }
    public AimAnalysisSettings(boolean enabled, int maxSamples, int windowSize,
                               double maxAngularSpeed, double maxAngularAcceleration) {
        if (maxSamples < 1 || windowSize < 2 || windowSize > maxSamples
                || !finiteNonNegative(maxAngularSpeed) || !finiteNonNegative(maxAngularAcceleration)) {
            throw new IllegalArgumentException("Invalid aim analysis settings");
        }
        this.enabled = enabled;
        this.maxSamples = maxSamples;
        this.windowSize = windowSize;
        this.maxAngularSpeed = maxAngularSpeed;
        this.maxAngularAcceleration = maxAngularAcceleration;
    }
    private static boolean finiteNonNegative(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value) && value >= 0.0D;
    }
    public boolean isEnabled() { return enabled; }
    public int getMaxSamples() { return maxSamples; }
    public int getWindowSize() { return windowSize; }
    public double getMaxAngularSpeed() { return maxAngularSpeed; }
    public double getMaxAngularAcceleration() { return maxAngularAcceleration; }
}