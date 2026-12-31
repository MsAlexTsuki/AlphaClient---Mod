package com.alpharip.staffmod.staffops.ideas;

/** Descriptive placement metrics for manual review; no automatic cheat verdict. */
public final class ScaffoldPatternAnalysis {
    private final int sampleCount;
    private final double meanIntervalMillis;
    private final double medianIntervalMillis;
    private final double sameColumnRatio;
    private final double averagePlayerToBlockDistance;

    public ScaffoldPatternAnalysis(
            int sampleCount,
            double meanIntervalMillis,
            double medianIntervalMillis,
            double sameColumnRatio,
            double averagePlayerToBlockDistance) {
        this.sampleCount = sampleCount;
        this.meanIntervalMillis = meanIntervalMillis;
        this.medianIntervalMillis = medianIntervalMillis;
        this.sameColumnRatio = sameColumnRatio;
        this.averagePlayerToBlockDistance = averagePlayerToBlockDistance;
    }

    public int getSampleCount() { return sampleCount; }
    public double getMeanIntervalMillis() { return meanIntervalMillis; }
    public double getMedianIntervalMillis() { return medianIntervalMillis; }
    public double getSameColumnRatio() { return sameColumnRatio; }
    public double getAveragePlayerToBlockDistance() { return averagePlayerToBlockDistance; }
}
