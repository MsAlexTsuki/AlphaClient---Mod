package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

/** Optional bounds for analyzing a collected event-reference snapshot. */
public final class DetectionEventCorrelationSettings {
    private final int maximumEntries;

    public DetectionEventCorrelationSettings(int maximumEntries) {
        this.maximumEntries = maximumEntries;
    }

    public static DetectionEventCorrelationSettings defaults() {
        return new DetectionEventCorrelationSettings(100000);
    }

    public int getMaximumEntries() {
        return maximumEntries;
    }
}
