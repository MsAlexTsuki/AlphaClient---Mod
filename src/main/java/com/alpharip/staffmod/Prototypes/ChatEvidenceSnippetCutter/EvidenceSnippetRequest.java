package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Selects a transcript range by zero-based indices or inclusive timestamps. */
public final class EvidenceSnippetRequest {
    public enum Mode { INDEX_RANGE, TIME_RANGE }

    private final Mode mode;
    private final int startIndex;
    private final int endIndexExclusive;
    private final long startTimeMillis;
    private final long endTimeMillis;
    private final int contextBefore;
    private final int contextAfter;

    private EvidenceSnippetRequest(Mode mode, int startIndex, int endIndexExclusive,
            long startTimeMillis, long endTimeMillis, int contextBefore, int contextAfter) {
        if (contextBefore < 0 || contextAfter < 0) {
            throw new IllegalArgumentException("Context counts cannot be negative");
        }
        this.mode = mode;
        this.startIndex = startIndex;
        this.endIndexExclusive = endIndexExclusive;
        this.startTimeMillis = startTimeMillis;
        this.endTimeMillis = endTimeMillis;
        this.contextBefore = contextBefore;
        this.contextAfter = contextAfter;
    }

    public static EvidenceSnippetRequest byIndex(int startInclusive, int endExclusive) {
        return byIndex(startInclusive, endExclusive, 0, 0);
    }

    public static EvidenceSnippetRequest byIndex(int startInclusive, int endExclusive,
            int contextBefore, int contextAfter) {
        return new EvidenceSnippetRequest(Mode.INDEX_RANGE, startInclusive, endExclusive,
                0L, 0L, contextBefore, contextAfter);
    }

    public static EvidenceSnippetRequest byTime(long startInclusiveMillis,
            long endInclusiveMillis, int contextBefore, int contextAfter) {
        return new EvidenceSnippetRequest(Mode.TIME_RANGE, 0, 0,
                startInclusiveMillis, endInclusiveMillis, contextBefore, contextAfter);
    }

    public Mode getMode() { return mode; }
    public int getStartIndex() { return startIndex; }
    public int getEndIndexExclusive() { return endIndexExclusive; }
    public long getStartTimeMillis() { return startTimeMillis; }
    public long getEndTimeMillis() { return endTimeMillis; }
    public int getContextBefore() { return contextBefore; }
    public int getContextAfter() { return contextAfter; }
}
