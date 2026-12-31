package com.alpharip.staffmod.staffops.ideas;
/** Immutable diagnostic snapshot. */
public final class BehaviorSimilarityEngineSnapshot {
    private final int sampleCount;
    private final long capturedAtMillis;
    public BehaviorSimilarityEngineSnapshot(int count, long time) {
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
