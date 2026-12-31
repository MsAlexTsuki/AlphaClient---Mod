package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Controls refresh cadence and safely resets after tick rollback or world changes. */
public final class BlockCounterRefreshController {
    private long lastTick = Long.MIN_VALUE;

    public synchronized boolean shouldRefresh(long tick, int interval) {
        int safeInterval = Math.max(1, interval);
        if (lastTick == Long.MIN_VALUE
                || tick < lastTick
                || tick - lastTick >= safeInterval) {
            lastTick = tick;
            return true;
        }
        return false;
    }

    public synchronized void reset() {
        lastTick = Long.MIN_VALUE;
    }
}
