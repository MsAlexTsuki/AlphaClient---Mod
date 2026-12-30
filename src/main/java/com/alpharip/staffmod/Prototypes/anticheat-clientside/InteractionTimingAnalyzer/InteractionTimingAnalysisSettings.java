package com.alpharip.staffmod.staffops.ideas;

/** Analysis bounds and histogram configuration; never limits recording. */
public final class InteractionTimingAnalysisSettings {
    public static final int DEFAULT_MAX_SAMPLES = 10000;
    public static final int DEFAULT_HISTOGRAM_BUCKETS = 10;

    private final int maximumSamples;
    private final int histogramBuckets;

    public InteractionTimingAnalysisSettings() {
        this(DEFAULT_MAX_SAMPLES, DEFAULT_HISTOGRAM_BUCKETS);
    }

    public InteractionTimingAnalysisSettings(int maximumSamples, int histogramBuckets) {
        this.maximumSamples = maximumSamples;
        this.histogramBuckets = histogramBuckets;
    }

    public int getMaximumSamples() { return maximumSamples; }
    public int getHistogramBuckets() { return histogramBuckets; }
}
