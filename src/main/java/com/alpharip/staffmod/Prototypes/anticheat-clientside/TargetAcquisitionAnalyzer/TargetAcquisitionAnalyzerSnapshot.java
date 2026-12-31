package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot. */
public final class TargetAcquisitionAnalyzerSnapshot {
    private final int count;
    private final long capturedAtMillis;
    public TargetAcquisitionAnalyzerSnapshot(int c, long t) {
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
