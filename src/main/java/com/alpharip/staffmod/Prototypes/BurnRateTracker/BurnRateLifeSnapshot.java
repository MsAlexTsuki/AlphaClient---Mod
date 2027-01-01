package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Immutable statistics for one life. */
public final class BurnRateLifeSnapshot {
    private final long lifeNumber, startedAt, endedAt;
    private final int gaps, potions, pearls, kills;
    public BurnRateLifeSnapshot(long number, long start, long end, int gaps, int potions, int pearls, int kills) {
        if (number < 1L || start < 0L || end < -1L || gaps < 0 || potions < 0 || pearls < 0 || kills < 0)
            throw new IllegalArgumentException("Invalid life snapshot");
        this.lifeNumber=number; this.startedAt=start; this.endedAt=end;
        this.gaps=gaps; this.potions=potions; this.pearls=pearls; this.kills=kills;
    }
    public long getLifeNumber() { return lifeNumber; }
    public long getStartedAt() { return startedAt; }
    public long getEndedAt() { return endedAt; }
    public int getGaps() { return gaps; }
    public int getPotions() { return potions; }
    public int getPearls() { return pearls; }
    public int getKills() { return kills; }
    public int getConsumables() { return gaps + potions + pearls; }
    public double getItemsPerKill() { return kills == 0 ? 0D : (double)getConsumables()/kills; }
    public boolean isActive() { return endedAt < 0L; }
}
