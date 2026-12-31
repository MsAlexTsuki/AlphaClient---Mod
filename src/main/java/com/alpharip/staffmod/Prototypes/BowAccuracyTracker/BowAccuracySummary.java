package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracySummary {
    private final int shots;
    private final int hits;
    private final int misses;
    private final int bestHitStreak;
    private final double accuracyPercent;
    private final long durationMillis;

    public BowAccuracySummary(int shots, int hits, int misses, int bestHitStreak,
                              double accuracyPercent, long durationMillis) {
        this.shots = shots;
        this.hits = hits;
        this.misses = misses;
        this.bestHitStreak = bestHitStreak;
        this.accuracyPercent = accuracyPercent;
        this.durationMillis = durationMillis;
    }

    public int getShots() { return shots; }
    public int getHits() { return hits; }
    public int getMisses() { return misses; }
    public int getBestHitStreak() { return bestHitStreak; }
    public double getAccuracyPercent() { return accuracyPercent; }
    public long getDurationMillis() { return durationMillis; }
}