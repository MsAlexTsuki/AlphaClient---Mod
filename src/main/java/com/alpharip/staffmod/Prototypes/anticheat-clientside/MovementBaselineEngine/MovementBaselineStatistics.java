package com.alpharip.staffmod.staffops.ideas;

/** Immutable descriptive statistics for caller-supplied scalar observations. */
public final class MovementBaselineStatistics {
    private final int count;
    private final int risingTransitions;
    private final int fallingTransitions;
    private final int equalTransitions;
    private final double minimum;
    private final double maximum;
    private final double mean;
    private final double median;
    private final double populationStandardDeviation;
    private final double averageAbsoluteChange;

    public MovementBaselineStatistics(int count, int risingTransitions, int fallingTransitions,
            int equalTransitions, double minimum, double maximum, double mean, double median,
            double populationStandardDeviation, double averageAbsoluteChange) {
        this.count = count;
        this.risingTransitions = risingTransitions;
        this.fallingTransitions = fallingTransitions;
        this.equalTransitions = equalTransitions;
        this.minimum = minimum;
        this.maximum = maximum;
        this.mean = mean;
        this.median = median;
        this.populationStandardDeviation = populationStandardDeviation;
        this.averageAbsoluteChange = averageAbsoluteChange;
    }

    public int getCount() { return count; }
    public int getRisingTransitions() { return risingTransitions; }
    public int getFallingTransitions() { return fallingTransitions; }
    public int getEqualTransitions() { return equalTransitions; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getMean() { return mean; }
    public double getMedian() { return median; }
    public double getPopulationStandardDeviation() { return populationStandardDeviation; }
    public double getAverageAbsoluteChange() { return averageAbsoluteChange; }
}
