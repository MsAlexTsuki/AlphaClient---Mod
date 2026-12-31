package com.alpharip.staffmod.staffops.ideas;

/** Descriptive timing distribution; consistency is not a cheat determination. */
public final class TimerPatternStatistics {
    private final int sampleCount;
    private final double minimumMillis;
    private final double maximumMillis;
    private final double meanMillis;
    private final double medianMillis;
    private final double standardDeviationMillis;
    private final double coefficientOfVariation;

    public TimerPatternStatistics(
            int sampleCount,
            double minimumMillis,
            double maximumMillis,
            double meanMillis,
            double medianMillis,
            double standardDeviationMillis,
            double coefficientOfVariation) {
        this.sampleCount = sampleCount;
        this.minimumMillis = minimumMillis;
        this.maximumMillis = maximumMillis;
        this.meanMillis = meanMillis;
        this.medianMillis = medianMillis;
        this.standardDeviationMillis = standardDeviationMillis;
        this.coefficientOfVariation = coefficientOfVariation;
    }

    public int getSampleCount() { return sampleCount; }
    public double getMinimumMillis() { return minimumMillis; }
    public double getMaximumMillis() { return maximumMillis; }
    public double getMeanMillis() { return meanMillis; }
    public double getMedianMillis() { return medianMillis; }
    public double getStandardDeviationMillis() { return standardDeviationMillis; }
    public double getCoefficientOfVariation() { return coefficientOfVariation; }
    public boolean isLowVariance(double threshold) {
        return sampleCount >= 2 && threshold >= 0.0D
                && coefficientOfVariation <= threshold;
    }
}
