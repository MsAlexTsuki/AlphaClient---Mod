package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot. */
public final class ScaffoldPatternDetectorSnapshot {
    private final int sampleCount;
    private final long capturedAtMillis;
    public ScaffoldPatternDetectorSnapshot(int count, long time) {
        sampleCount=count;
        capturedAtMillis=time;
    }
    public int getSampleCount() {
        return sampleCount;
    }
    public long getCapturedAtMillis() {
        return capturedAtMillis;
    }
}
