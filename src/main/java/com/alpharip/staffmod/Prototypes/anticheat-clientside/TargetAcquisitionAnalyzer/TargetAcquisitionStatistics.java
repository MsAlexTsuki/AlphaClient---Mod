package com.alpharip.staffmod.staffops.ideas;

/** Descriptive reaction-time statistics; not a cheat verdict. */
public final class TargetAcquisitionStatistics {
    private final int sampleCount;
    private final double minimum;
    private final double maximum;
    private final double mean;
    private final double median;
    private final double standardDeviation;

    public TargetAcquisitionStatistics(
            int sampleCount,
            double minimum,
            double maximum,
            double mean,
            double median,
            double standardDeviation) {
        this.sampleCount = sampleCount;
        this.minimum = minimum;
        this.maximum = maximum;
        this.mean = mean;
        this.median = median;
        this.standardDeviation = standardDeviation;
    }

    public int getSampleCount() { return sampleCount; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getMean() { return mean; }
    public double getMedian() { return median; }
    public double getStandardDeviation() { return standardDeviation; }
}
