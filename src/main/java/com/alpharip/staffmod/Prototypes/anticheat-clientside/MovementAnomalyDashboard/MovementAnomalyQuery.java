package com.alpharip.staffmod.staffops.ideas;

/** Filters movement observations by player, metric and timestamp window. */
public final class MovementAnomalyQuery {
    private final String playerId;
    private final String metric;
    private final long fromMillis;
    private final long toMillis;
    private final int limit;

    public MovementAnomalyQuery(String playerId, String metric, long fromMillis, long toMillis, int limit) {
        if (fromMillis < 0L || toMillis < fromMillis || limit < 1) {
            throw new IllegalArgumentException("Invalid query range or limit.");
        }
        this.playerId = clean(playerId);
        this.metric = clean(metric);
        this.fromMillis = fromMillis;
        this.toMillis = toMillis;
        this.limit = limit;
    }

    public boolean matches(MovementAnomalyEvent event) {
        return event != null
                && (playerId.isEmpty() || playerId.equals(event.getPlayerId()))
                && (metric.isEmpty() || metric.equals(event.getMetric()))
                && event.getTimestampMillis() >= fromMillis
                && event.getTimestampMillis() <= toMillis;
    }

    public int getLimit() { return limit; }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
