package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

/** Optional source and inclusive timestamp filters. */
public final class AimAccelerationQuery {
    private final String sourceId;
    private final long fromInclusive;
    private final long toInclusive;
    public AimAccelerationQuery(String sourceId, long fromInclusive, long toInclusive) {
        if (fromInclusive < 0L || toInclusive < fromInclusive) { throw new IllegalArgumentException("Invalid time range"); }
        this.sourceId = sourceId; this.fromInclusive = fromInclusive; this.toInclusive = toInclusive;
    }
    public String getSourceId() { return sourceId; }
    public long getFromInclusive() { return fromInclusive; }
    public long getToInclusive() { return toInclusive; }
}
