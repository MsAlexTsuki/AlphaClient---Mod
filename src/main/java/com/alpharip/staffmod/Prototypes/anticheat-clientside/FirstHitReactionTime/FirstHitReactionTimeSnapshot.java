package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Immutable point-in-time state of one first-hit observation. */
public final class FirstHitReactionTimeSnapshot {
    private final long observationStartMillis;
    private final long firstHitReactionMillis;

    public FirstHitReactionTimeSnapshot(long observationStartMillis, long firstHitReactionMillis) {
        this.observationStartMillis = observationStartMillis;
        this.firstHitReactionMillis = firstHitReactionMillis;
    }

    public long getObservationStartMillis() { return observationStartMillis; }
    public long getFirstHitReactionMillis() { return firstHitReactionMillis; }
    public boolean hasObservation() { return observationStartMillis >= 0L; }
    public boolean hasFirstHit() { return firstHitReactionMillis >= 0L; }
    public boolean isPending() { return hasObservation() && !hasFirstHit(); }
}
