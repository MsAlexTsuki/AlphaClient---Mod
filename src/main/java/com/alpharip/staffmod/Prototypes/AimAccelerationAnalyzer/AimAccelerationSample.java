package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

/** One caller-supplied scalar observation. Its unit and interpretation are intentionally unspecified. */
public final class AimAccelerationSample {
    private final String sourceId;
    private final long timestamp;
    private final double value;

    public AimAccelerationSample(String sourceId, long timestamp, double value) {
        this.sourceId = sourceId;
        this.timestamp = timestamp;
        this.value = value;
    }
    public String getSourceId() { return sourceId; }
    public long getTimestamp() { return timestamp; }
    public double getValue() { return value; }
}
