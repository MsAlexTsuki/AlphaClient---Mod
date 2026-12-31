package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime.FirstHitReactionTimeAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime.FirstHitReactionTimeResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime.FirstHitReactionTimeSnapshot;

/**
 * Stores elapsed time between a combat observation starting and the first hit.
 * Detection of the observation and hit events must be wired into the client.
 */
public final class FirstHitReactionTime {
    private long observationStartMillis = -1L;
    private long firstHitReactionMillis = -1L;

    public synchronized void startObservation(long timestampMillis) {
        observationStartMillis = timestampMillis;
        firstHitReactionMillis = -1L;
    }

    public synchronized boolean recordFirstHit(long timestampMillis) {
        if (observationStartMillis < 0L || firstHitReactionMillis >= 0L
                || timestampMillis < observationStartMillis) {
            return false;
        }
        firstHitReactionMillis = timestampMillis - observationStartMillis;
        return true;
    }

    public synchronized long getFirstHitReactionMillis() {
        return firstHitReactionMillis;
    }

    public synchronized boolean hasFirstHit() {
        return firstHitReactionMillis >= 0L;
    }

    public synchronized void reset() {
        observationStartMillis = -1L;
        firstHitReactionMillis = -1L;
    }

    /** Returns an immutable copy of the current observation state. */
    public synchronized FirstHitReactionTimeSnapshot snapshot() {
        return new FirstHitReactionTimeSnapshot(observationStartMillis, firstHitReactionMillis);
    }

    /** Reviews the current state without changing the observation. */
    public synchronized FirstHitReactionTimeResult analyze() {
        return new FirstHitReactionTimeAnalysisService().analyze(snapshot());
    }
}
