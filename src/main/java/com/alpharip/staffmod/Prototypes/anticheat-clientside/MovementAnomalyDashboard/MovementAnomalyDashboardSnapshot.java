package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot. */
public final class MovementAnomalyDashboardSnapshot {
    private final boolean enabled;
    private final int entryCount;
    private final long capturedAtMillis;
    public MovementAnomalyDashboardSnapshot(boolean e, int c, long t) {
        enabled=e;
        entryCount=c;
        capturedAtMillis=t;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public int getEntryCount() {
        return entryCount;
    }
    public long getCapturedAtMillis() {
        return capturedAtMillis;
    }
}
