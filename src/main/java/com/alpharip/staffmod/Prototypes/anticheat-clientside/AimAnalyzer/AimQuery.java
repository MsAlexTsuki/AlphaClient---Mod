package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Optional source and inclusive timestamp constraints for an analysis request. */
public final class AimQuery {
    private final String sourceId;
    private final long startMillis;
    private final long endMillis;
    public AimQuery(String sourceId, long startMillis, long endMillis) {
        if (startMillis < 0L || endMillis < startMillis) throw new IllegalArgumentException("Invalid time range");
        this.sourceId = sourceId;
        this.startMillis = startMillis;
        this.endMillis = endMillis;
    }
    public static AimQuery all() { return new AimQuery(null, 0L, Long.MAX_VALUE); }
    public String getSourceId() { return sourceId; }
    public long getStartMillis() { return startMillis; }
    public long getEndMillis() { return endMillis; }
}