package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownSnapshot {
    private final RodCooldownState state;
    private final long remainingMillis;
    private final long totalMillis;
    private final int castsRecorded;

    public RodCooldownSnapshot(RodCooldownState state, long remainingMillis, long totalMillis, int castsRecorded) {
        this.state = state;
        this.remainingMillis = Math.max(0L, remainingMillis);
        this.totalMillis = Math.max(0L, totalMillis);
        this.castsRecorded = Math.max(0, castsRecorded);
    }
    public RodCooldownState getState() { return state; }
    public long getRemainingMillis() { return remainingMillis; }
    public long getTotalMillis() { return totalMillis; }
    public int getCastsRecorded() { return castsRecorded; }
    public double getProgress() {
        if (totalMillis <= 0L) return 1.0D;
        return Math.max(0.0D, Math.min(1.0D, 1.0D - (double) remainingMillis / (double) totalMillis));
    }
    public boolean isReady() { return state == RodCooldownState.READY; }
}
