package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Immutable yaw/pitch sample supplied by a caller; no live game source is attached. */
public final class AimSample {
    private final String sourceId;
    private final long timestampMillis;
    private final float yaw;
    private final float pitch;

    public AimSample(String sourceId, long timestampMillis, float yaw, float pitch) {
        this.sourceId = sourceId;
        this.timestampMillis = timestampMillis;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    public String getSourceId() { return sourceId; }
    public long getTimestampMillis() { return timestampMillis; }
    public float getYaw() { return yaw; }
    public float getPitch() { return pitch; }
}