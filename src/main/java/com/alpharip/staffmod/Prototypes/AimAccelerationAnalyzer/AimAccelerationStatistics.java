package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.List;

public final class AimAccelerationStatistics {
    private final int count;
    private final double minimum, maximum, mean, variance, standardDeviation;
    private AimAccelerationStatistics(int count, double minimum, double maximum, double mean, double variance) {
        this.count = count; this.minimum = minimum; this.maximum = maximum; this.mean = mean;
        this.variance = variance; this.standardDeviation = Math.sqrt(variance);
    }
    public static AimAccelerationStatistics calculate(List<AimAccelerationSample> samples) {
        if (samples == null || samples.isEmpty()) { return new AimAccelerationStatistics(0, 0, 0, 0, 0); }
        double min = Double.POSITIVE_INFINITY, max = Double.NEGATIVE_INFINITY, sum = 0;
        for (AimAccelerationSample sample : samples) {
            double v = sample.getValue(); min = Math.min(min, v); max = Math.max(max, v); sum += v;
        }
        double mean = sum / samples.size(), squared = 0;
        for (AimAccelerationSample sample : samples) { double d = sample.getValue() - mean; squared += d * d; }
        return new AimAccelerationStatistics(samples.size(), min, max, mean,
                samples.size() > 1 ? squared / (samples.size() - 1) : 0.0D);
    }
    public int getCount() { return count; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getMean() { return mean; }
    public double getVariance() { return variance; }
    public double getStandardDeviation() { return standardDeviation; }
}
