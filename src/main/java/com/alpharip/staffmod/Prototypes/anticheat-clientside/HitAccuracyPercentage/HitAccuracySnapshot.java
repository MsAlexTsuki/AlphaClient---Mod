package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Immutable snapshot of caller-reported attempts and successful hits. */
public final class HitAccuracySnapshot {
    private final long attempts;
    private final long hits;

    public HitAccuracySnapshot(long attempts, long hits) {
        this.attempts = attempts;
        this.hits = hits;
    }

    public long getAttempts() { return attempts; }
    public long getHits() { return hits; }
}
