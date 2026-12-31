package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

/** Descriptive statistics for the supplied numeric sample. */
public final class GroundMovementStatistics {
    private final int observationCount;
    private final int negativeCount;
    private final int zeroCount;
    private final int positiveCount;
    private final double minimum;
    private final double maximum;
    private final double average;
    private final double median;

    public GroundMovementStatistics(int observationCount, int negativeCount, int zeroCount,
            int positiveCount, double minimum, double maximum, double average, double median) {
        this.observationCount = observationCount;
        this.negativeCount = negativeCount;
        this.zeroCount = zeroCount;
        this.positiveCount = positiveCount;
        this.minimum = minimum;
        this.maximum = maximum;
        this.average = average;
        this.median = median;
    }
    public int getObservationCount() { return observationCount; }
    public int getNegativeCount() { return negativeCount; }
    public int getZeroCount() { return zeroCount; }
    public int getPositiveCount() { return positiveCount; }
    public double getMinimum() { return minimum; }
    public double getMaximum() { return maximum; }
    public double getAverage() { return average; }
    public double getMedian() { return median; }
}
