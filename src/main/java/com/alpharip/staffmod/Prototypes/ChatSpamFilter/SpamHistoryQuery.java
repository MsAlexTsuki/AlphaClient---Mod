package com.alpharip.staffmod.chatspamfilter;

public final class SpamHistoryQuery {
    private final String playerId;
    private final long fromInclusive;
    private final long toInclusive;
    private final int limit;

    public SpamHistoryQuery(String playerId, long fromInclusive, long toInclusive, int limit) {
        if (fromInclusive < 0L || toInclusive < 0L || limit < 1) throw new IllegalArgumentException("invalid history query");
        if (toInclusive > 0L && fromInclusive > 0L && toInclusive < fromInclusive) throw new IllegalArgumentException("invalid time range");
        this.playerId = playerId == null ? "" : playerId;
        this.fromInclusive = fromInclusive;
        this.toInclusive = toInclusive;
        this.limit = limit;
    }

    public String getPlayerId() { return playerId; }
    public long getFromInclusive() { return fromInclusive; }
    public long getToInclusive() { return toInclusive; }
    public int getLimit() { return limit; }
}