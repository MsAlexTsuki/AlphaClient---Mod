package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Immutable session-wide totals and current-life snapshot. */
public final class BurnRateSessionSummary {
    private final long startedAt, snapshotAt;
    private final int completedLives,gaps,potions,pearls,kills;
    private final BurnRateLifeSnapshot activeLife;
    public BurnRateSessionSummary(long start,long now,int lives,int gaps,int potions,int pearls,int kills,BurnRateLifeSnapshot active) {
        if (start < 0L || now < start || lives < 0 || gaps < 0 || potions < 0 || pearls < 0 || kills < 0)
            throw new IllegalArgumentException("Invalid session summary");
        this.startedAt=start; this.snapshotAt=now; this.completedLives=lives;
        this.gaps=gaps; this.potions=potions; this.pearls=pearls; this.kills=kills; this.activeLife=active;
    }
    public long getSessionStartedAt(){return startedAt;}
    public long getSnapshotAt(){return snapshotAt;}
    public int getCompletedLives(){return completedLives;}
    public int getGaps(){return gaps;}
    public int getPotions(){return potions;}
    public int getPearls(){return pearls;}
    public int getKills(){return kills;}
    public BurnRateLifeSnapshot getActiveLife(){return activeLife;}
    public int getConsumables(){return gaps+potions+pearls;}
    public double getItemsPerKill(){return kills==0?0D:(double)getConsumables()/kills;}
}
