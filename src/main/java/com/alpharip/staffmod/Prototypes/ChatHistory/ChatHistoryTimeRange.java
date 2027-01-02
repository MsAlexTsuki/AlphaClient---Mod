package com.alpharip.staffmod.chathistory;

/** Inclusive timestamp interval used by transcript queries and reports. */
public final class ChatHistoryTimeRange {
    private final long startInclusive;
    private final long endInclusive;

    public ChatHistoryTimeRange(long startInclusive, long endInclusive) {
        if (startInclusive < 0L || endInclusive < startInclusive) {
            throw new IllegalArgumentException("Invalid time range.");
        }
        this.startInclusive = startInclusive;
        this.endInclusive = endInclusive;
    }

    public long getStartInclusive() { return startInclusive; }
    public long getEndInclusive() { return endInclusive; }
    public boolean contains(long timestamp) {
        return timestamp >= startInclusive && timestamp <= endInclusive;
    }
}