package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Mutable counter for one life; callers receive immutable snapshots. */
public final class BurnRateLifeTracker {
    private final long number, startedAt;
    private int gaps, potions, pearls, kills;
    private long endedAt = -1L;
    public BurnRateLifeTracker(long number, long startedAt) {
        if (number < 1L || startedAt < 0L) throw new IllegalArgumentException("Invalid life identity");
        this.number=number; this.startedAt=startedAt;
    }
    public void record(BurnRateItem item, int amount) {
        ensureActive();
        if (item == null || amount < 1) throw new IllegalArgumentException("Invalid resource amount");
        switch(item) {
            case GAP: gaps=add(gaps,amount); break;
            case POTION: potions=add(potions,amount); break;
            case PEARL: pearls=add(pearls,amount); break;
            default: throw new IllegalArgumentException("Unsupported item");
        }
    }
    public void recordKill() { ensureActive(); kills=add(kills,1); }
    public BurnRateLifeSnapshot end(long time) {
        if (time < startedAt) throw new IllegalArgumentException("End precedes start");
        if (endedAt < 0L) endedAt=time;
        return snapshot();
    }
    public BurnRateLifeSnapshot snapshot() {
        return new BurnRateLifeSnapshot(number,startedAt,endedAt,gaps,potions,pearls,kills);
    }
    private void ensureActive() { if (endedAt >= 0L) throw new IllegalStateException("Life has ended"); }
    private static int add(int value,int amount) {
        if (amount > Integer.MAX_VALUE-value) throw new IllegalStateException("Counter overflow");
        return value+amount;
    }
}
