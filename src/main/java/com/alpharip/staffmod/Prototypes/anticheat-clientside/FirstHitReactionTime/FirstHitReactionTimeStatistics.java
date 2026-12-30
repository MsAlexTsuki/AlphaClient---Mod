package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Descriptive values for one observation; unavailable reaction time uses -1L. */
public final class FirstHitReactionTimeStatistics {
    private final boolean observationAvailable;
    private final boolean firstHitAvailable;
    private final long observationStartMillis;
    private final long reactionTimeMillis;

    public FirstHitReactionTimeStatistics(boolean observationAvailable, boolean firstHitAvailable,
            long observationStartMillis, long reactionTimeMillis) {
        this.observationAvailable = observationAvailable;
        this.firstHitAvailable = firstHitAvailable;
        this.observationStartMillis = observationStartMillis;
        this.reactionTimeMillis = reactionTimeMillis;
    }

    public boolean isObservationAvailable() { return observationAvailable; }
    public boolean isFirstHitAvailable() { return firstHitAvailable; }
    public long getObservationStartMillis() { return observationStartMillis; }
    public long getReactionTimeMillis() { return reactionTimeMillis; }
}
