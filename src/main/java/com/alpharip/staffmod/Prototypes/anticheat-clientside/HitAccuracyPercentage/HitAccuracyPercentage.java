package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage.HitAccuracyAnalysisResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage.HitAccuracyAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage.HitAccuracySnapshot;

/** Tracks caller-reported hit attempts and successful hits. */
public class HitAccuracyPercentage {
    private long attempts;
    private long hits;

    public synchronized void recordAttempt(boolean successful) {
        attempts++;
        if (successful) {
            hits++;
        }
    }

    public synchronized long getAttempts() {
        return attempts;
    }

    public synchronized long getHits() {
        return hits;
    }

    public synchronized double getAccuracyPercent() {
        return attempts == 0 ? 0.0 : (double) hits * 100.0 / attempts;
    }

    /** Returns an immutable point-in-time copy of the counters. */
    public synchronized HitAccuracySnapshot snapshot() {
        return new HitAccuracySnapshot(attempts, hits);
    }

    /** Produces a descriptive report from a point-in-time copy. */
    public synchronized HitAccuracyAnalysisResult analyze() {
        return new HitAccuracyAnalysisService().analyze(snapshot());
    }
}
