package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

/** Descriptive statistics for adjacent timestamp differences, expressed in milliseconds. */
public final class FastPlaceStatistics {
    private final int timestampCount;
    private final int intervalCount;
    private final int negativeIntervalCount;
    private final int zeroIntervalCount;
    private final long shortestIntervalMillis;
    private final long longestIntervalMillis;
    private final double meanIntervalMillis;
    private final double medianIntervalMillis;
    private final double percentile95Millis;
    private final double populationStandardDeviationMillis;

    public FastPlaceStatistics(int timestampCount, int intervalCount, int negativeIntervalCount,
            int zeroIntervalCount, long shortestIntervalMillis, long longestIntervalMillis,
            double meanIntervalMillis, double medianIntervalMillis, double percentile95Millis,
            double populationStandardDeviationMillis) {
        this.timestampCount = timestampCount;
        this.intervalCount = intervalCount;
        this.negativeIntervalCount = negativeIntervalCount;
        this.zeroIntervalCount = zeroIntervalCount;
        this.shortestIntervalMillis = shortestIntervalMillis;
        this.longestIntervalMillis = longestIntervalMillis;
        this.meanIntervalMillis = meanIntervalMillis;
        this.medianIntervalMillis = medianIntervalMillis;
        this.percentile95Millis = percentile95Millis;
        this.populationStandardDeviationMillis = populationStandardDeviationMillis;
    }

    public int getTimestampCount() { return timestampCount; }
    public int getIntervalCount() { return intervalCount; }
    public int getNegativeIntervalCount() { return negativeIntervalCount; }
    public int getZeroIntervalCount() { return zeroIntervalCount; }
    public long getShortestIntervalMillis() { return shortestIntervalMillis; }
    public long getLongestIntervalMillis() { return longestIntervalMillis; }
    public double getMeanIntervalMillis() { return meanIntervalMillis; }
    public double getMedianIntervalMillis() { return medianIntervalMillis; }
    public double getPercentile95Millis() { return percentile95Millis; }
    public double getPopulationStandardDeviationMillis() { return populationStandardDeviationMillis; }
}
