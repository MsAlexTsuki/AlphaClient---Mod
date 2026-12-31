package com.alpharip.staffmod.staffops.ideas;

/** Descriptive statistics for the supplied vector magnitudes. */
public final class VelocityAnalysisStatistics {
    private final int count;
    private final double minimum;
    private final double maximum;
    private final double mean;
    private final double median;
    private final double populationStandardDeviation;

    public VelocityAnalysisStatistics(int count, double minimum, double maximum,
                                      double mean, double median, double standardDeviation) {
        this.count = count;
        this.minimum = minimum;
        this.maximum = maximum;
        this.mean = mean;
        this.median = median;
        this.populationStandardDeviation = standardDeviation;
    }
    public int getCount() { return count; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getMean() { return mean; }
    public double getMedian() { return median; }
    public double getPopulationStandardDeviation() { return populationStandardDeviation; }
}
