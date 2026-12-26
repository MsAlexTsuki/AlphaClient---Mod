package com.alpharip.staffmod.prototypes.bowaccuracytracker;

import java.util.List;

public final class BowAccuracyStats {
    private BowAccuracyStats() { }

    public static BowAccuracySummary summarize(List<BowShot> shots, long startedAt, long endedAt) {
        int hits = 0, misses = 0, streak = 0, bestStreak = 0;
        if (shots != null) {
            for (BowShot shot : shots) {
                if (shot.getOutcome() == BowShotOutcome.HIT) {
                    hits++;
                    streak++;
                    bestStreak = Math.max(bestStreak, streak);
                } else {
                    misses++;
                    streak = 0;
                }
            }
        }
        int total = hits + misses;
        double accuracy = total == 0 ? 0.0D : (hits * 100.0D) / total;
        return new BowAccuracySummary(total, hits, misses, bestStreak, accuracy,
                Math.max(0L, endedAt - startedAt));
    }
}