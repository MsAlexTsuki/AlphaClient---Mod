package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Immutable descriptive totals and hit-accuracy percentage. */
public final class HitAccuracyStatistics {
    private final long attempts;
    private final long hits;
    private final long misses;
    private final double accuracyPercent;

    public HitAccuracyStatistics(long attempts, long hits, long misses, double accuracyPercent) {
        this.attempts = attempts;
        this.hits = hits;
        this.misses = misses;
        this.accuracyPercent = accuracyPercent;
    }

    public long getAttempts() { return attempts; }
    public long getHits() { return hits; }
    public long getMisses() { return misses; }
    public double getAccuracyPercent() { return accuracyPercent; }
    public boolean hasAttempts() { return attempts > 0L; }
}
