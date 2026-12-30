package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

/** Descriptive statistics for supplied break durations, expressed in milliseconds. */
public final class FastBreakStatistics {
    private final int sampleCount;
    private final int zeroDurationCount;
    private final long shortestMillis;
    private final long longestMillis;
    private final double meanMillis;
    private final double medianMillis;
    private final double percentile95Millis;
    private final double populationStandardDeviationMillis;

    public FastBreakStatistics(int sampleCount, int zeroDurationCount, long shortestMillis,
            long longestMillis, double meanMillis, double medianMillis, double percentile95Millis,
            double populationStandardDeviationMillis) {
        this.sampleCount = sampleCount;
        this.zeroDurationCount = zeroDurationCount;
        this.shortestMillis = shortestMillis;
        this.longestMillis = longestMillis;
        this.meanMillis = meanMillis;
        this.medianMillis = medianMillis;
        this.percentile95Millis = percentile95Millis;
        this.populationStandardDeviationMillis = populationStandardDeviationMillis;
    }

    public int getSampleCount() { return sampleCount; }
    public int getZeroDurationCount() { return zeroDurationCount; }
    public long getShortestMillis() { return shortestMillis; }
    public long getLongestMillis() { return longestMillis; }
    public double getMeanMillis() { return meanMillis; }
    public double getMedianMillis() { return medianMillis; }
    public double getPercentile95Millis() { return percentile95Millis; }
    public double getPopulationStandardDeviationMillis() { return populationStandardDeviationMillis; }
}
