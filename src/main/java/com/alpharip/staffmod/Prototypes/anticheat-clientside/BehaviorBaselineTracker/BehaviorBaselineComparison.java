package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;
/** Descriptive comparison between a current value and a supplied baseline. */
public final class BehaviorBaselineComparison {
    private final double currentValue, baselineMean, difference, standardDeviationDistance;
    private final boolean standardDeviationAvailable;
    public BehaviorBaselineComparison(double currentValue, double baselineMean, double difference,
    double standardDeviationDistance, boolean standardDeviationAvailable) {
        this.currentValue=currentValue;
        this.baselineMean=baselineMean;
        this.difference=difference;
        this.standardDeviationDistance=standardDeviationDistance;
        this.standardDeviationAvailable=standardDeviationAvailable;
    }
    public double getCurrentValue() {
        return currentValue;
    }
    public double getBaselineMean() {
        return baselineMean;
    }
    public double getDifference() {
        return difference;
    }
    public double getStandardDeviationDistance() {
        return standardDeviationDistance;
    }
    public boolean isStandardDeviationAvailable() {
        return standardDeviationAvailable;
    }
}
