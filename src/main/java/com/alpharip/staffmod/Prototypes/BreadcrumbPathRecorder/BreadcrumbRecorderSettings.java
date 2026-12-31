package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Immutable validated recorder settings. */
public final class BreadcrumbRecorderSettings {
    private final boolean enabled;
    private final int maximumPoints;
    private final double minimumPointDistance;
    private final long minimumSampleIntervalMillis;
    public BreadcrumbRecorderSettings(boolean enabled, int maximumPoints, double minimumPointDistance, long minimumSampleIntervalMillis) {
        if (maximumPoints < 2) throw new IllegalArgumentException("maximumPoints must be at least 2.");
        if (!finite(minimumPointDistance) || minimumPointDistance < 0.0D) throw new IllegalArgumentException("minimumPointDistance must be finite and non-negative.");
        if (minimumSampleIntervalMillis < 0L) throw new IllegalArgumentException("minimumSampleIntervalMillis cannot be negative.");
        this.enabled = enabled; this.maximumPoints = maximumPoints;
        this.minimumPointDistance = minimumPointDistance; this.minimumSampleIntervalMillis = minimumSampleIntervalMillis;
    }
    public static BreadcrumbRecorderSettings defaults() { return new BreadcrumbRecorderSettings(true, 500, 2.0D, 0L); }
    public boolean isEnabled() { return enabled; }
    public int getMaximumPoints() { return maximumPoints; }
    public double getMinimumPointDistance() { return minimumPointDistance; }
    public long getMinimumSampleIntervalMillis() { return minimumSampleIntervalMillis; }
    private static boolean finite(double value) { return !Double.isNaN(value) && !Double.isInfinite(value); }
}
