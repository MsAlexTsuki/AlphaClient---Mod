package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot for BehaviorPatternLibrary. */
public final class BehaviorPatternLibrarySnapshot {
    private final int count;
    private final long capturedAtMillis;
    public BehaviorPatternLibrarySnapshot(int count, long capturedAtMillis) {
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
