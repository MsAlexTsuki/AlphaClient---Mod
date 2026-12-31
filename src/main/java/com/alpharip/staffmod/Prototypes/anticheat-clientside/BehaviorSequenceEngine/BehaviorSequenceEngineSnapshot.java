package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot for BehaviorSequenceEngine. */
public final class BehaviorSequenceEngineSnapshot {
    private final int count;
    private final long capturedAtMillis;
    public BehaviorSequenceEngineSnapshot(int count, long capturedAtMillis) {
        this.count=count;
        this.capturedAtMillis=capturedAtMillis;
    }
    public int getCount() {
        return count;
    }
    public long getCapturedAtMillis() {
        return capturedAtMillis;
    }
}
