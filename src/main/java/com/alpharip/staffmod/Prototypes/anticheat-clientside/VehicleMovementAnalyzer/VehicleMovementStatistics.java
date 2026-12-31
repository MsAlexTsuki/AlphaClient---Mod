package com.alpharip.staffmod.staffops.ideas;

/** Descriptive distribution statistics for one scalar observation sequence. */
public final class VehicleMovementStatistics {
    private final int count;
    private final double minimum;
    private final double maximum;
    private final double mean;
    private final double median;
    private final double variance;
    private final double standardDeviation;
    private final double range;

    public VehicleMovementStatistics(int count, double minimum, double maximum,
                                     double mean, double median, double variance) {
        this.count = count;
        this.minimum = minimum;
        this.maximum = maximum;
        this.mean = mean;
        this.median = median;
        this.variance = variance;
        this.standardDeviation = Math.sqrt(variance);
        this.range = maximum - minimum;
    }

    public int getCount() { return count; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getMean() { return mean; }
    public double getMedian() { return median; }
    public double getVariance() { return variance; }
    public double getStandardDeviation() { return standardDeviation; }
    public double getRange() { return range; }
}
