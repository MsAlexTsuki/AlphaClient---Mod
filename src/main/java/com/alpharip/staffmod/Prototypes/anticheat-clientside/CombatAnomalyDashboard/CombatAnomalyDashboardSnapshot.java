package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot. */
public final class CombatAnomalyDashboardSnapshot {
    private final int count;
    private final long capturedAtMillis;
    public CombatAnomalyDashboardSnapshot(int c, long t) {
        count=c;
        capturedAtMillis=t;
    }
    public int getCount() {
        return count;
    }
    public long getCapturedAtMillis() {
        return capturedAtMillis;
    }
}
