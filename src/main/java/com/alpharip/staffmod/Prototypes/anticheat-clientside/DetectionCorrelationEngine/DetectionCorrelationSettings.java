package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

/** Limits for an optional analysis of the collected correlation groups. */
public final class DetectionCorrelationSettings {
    private final int maximumGroups;
    private final int maximumSignals;

    public DetectionCorrelationSettings(int maximumGroups, int maximumSignals) {
        this.maximumGroups = maximumGroups;
        this.maximumSignals = maximumSignals;
    }

    public static DetectionCorrelationSettings defaults() {
        return new DetectionCorrelationSettings(10000, 100000);
    }

    public int getMaximumGroups() { return maximumGroups; }
    public int getMaximumSignals() { return maximumSignals; }
}
