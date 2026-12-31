package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;
/** Descriptive statistics for a non-empty numeric observation series. */
public final class BehaviorBaselineStatistics {
    private final int count;
    private final double minimum, maximum, mean, median, standardDeviation;
    public BehaviorBaselineStatistics(int count, double minimum, double maximum, double mean,
    double median, double standardDeviation) {
        this.count=count;
        this.minimum=minimum;
        this.maximum=maximum;
        this.mean=mean;
        this.median=median;
        this.standardDeviation=standardDeviation;
    }
    public int getCount() {
        return count;
    }
    public double getMinimum() {
        return minimum;
    }
    public double getMaximum() {
        return maximum;
    }
    public double getMean() {
        return mean;
    }
    public double getMedian() {
        return median;
    }
    public double getStandardDeviation() {
        return standardDeviation;
    }
}
