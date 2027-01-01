package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Privacy-preserving group summary; contains no subject identifiers or individual scores. */
public final class AggregateWellbeingReport {
    private final int sampleSize;
    private final int low;
    private final int moderate;
    private final int high;
    private final double averageScore;

    public AggregateWellbeingReport(int sampleSize, int low, int moderate, int high, double averageScore) {
        this.sampleSize = sampleSize;
        this.low = low;
        this.moderate = moderate;
        this.high = high;
        this.averageScore = averageScore;
    }

    public int getSampleSize() { return sampleSize; }
    public int getLow() { return low; }
    public int getModerate() { return moderate; }
    public int getHigh() { return high; }
    public double getAverageScore() { return averageScore; }
}
