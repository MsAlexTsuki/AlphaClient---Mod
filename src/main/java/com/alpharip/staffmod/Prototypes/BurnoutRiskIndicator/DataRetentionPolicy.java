package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Retention configuration for locally stored observations and assessment history. */
public final class DataRetentionPolicy {
    private final long retentionMillis;

    public DataRetentionPolicy(long retentionMillis) {
        if (retentionMillis < 86400000L) {
            throw new IllegalArgumentException("Retention must be at least one day.");
        }
        this.retentionMillis = retentionMillis;
    }

    public long getRetentionMillis() { return retentionMillis; }
    public long cutoff(long now) { return Math.max(0L, now - retentionMillis); }
}
