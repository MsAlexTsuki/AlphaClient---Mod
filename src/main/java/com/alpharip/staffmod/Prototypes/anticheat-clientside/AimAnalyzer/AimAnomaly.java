package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** One threshold crossing in the supplied rotation samples. */
public final class AimAnomaly {
    private final AimAnomalyType type;
    private final String sourceId;
    private final long timestampMillis;
    private final double observedValue;
    private final double threshold;
    public AimAnomaly(AimAnomalyType type, String sourceId, long timestampMillis, double observedValue, double threshold) {
        this.type=type; this.sourceId=sourceId; this.timestampMillis=timestampMillis;
        this.observedValue=observedValue; this.threshold=threshold;
    }
    public AimAnomalyType getType(){return type;} public String getSourceId(){return sourceId;}
    public long getTimestampMillis(){return timestampMillis;} public double getObservedValue(){return observedValue;}
    public double getThreshold(){return threshold;}
}