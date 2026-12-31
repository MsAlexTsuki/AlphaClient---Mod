package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterRefreshController {
    private long lastTick=Long.MIN_VALUE;
    public synchronized boolean shouldRefresh(long tick, int interval) {
        if(interval<1)interval=1;
        if(lastTick==Long.MIN_VALUE||tick<lastTick||tick-lastTick>=interval) {
            lastTick=tick;
            return true;
        }
        return false;
    }
    public synchronized void reset() {
        lastTick=Long.MIN_VALUE;
    }
}
