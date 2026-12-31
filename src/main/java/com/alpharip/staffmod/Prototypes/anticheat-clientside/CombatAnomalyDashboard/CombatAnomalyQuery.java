package com.alpharip.staffmod.staffops.ideas;

/** Optional filters for combat anomaly history queries. */
public final class CombatAnomalyQuery {
    private final String playerId;
    private final String type;
    private final long fromMillis;
    private final long toMillis;
    private final int limit;

    public CombatAnomalyQuery(String playerId, String type, long fromMillis, long toMillis, int limit) {
        if (fromMillis < 0L || toMillis < fromMillis || limit < 1) {
            throw new IllegalArgumentException("Invalid time range or query limit.");
        }
        this.playerId = clean(playerId);
        this.type = clean(type);
        this.fromMillis = fromMillis;
        this.toMillis = toMillis;
        this.limit = limit;
    }

    public boolean matches(CombatAnomalyEvent event) {
        return event != null
                && (playerId.isEmpty() || playerId.equals(event.getPlayerId()))
                && (type.isEmpty() || type.equals(event.getType()))
                && event.getTimestampMillis() >= fromMillis
                && event.getTimestampMillis() <= toMillis;
    }

    public int getLimit() { return limit; }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
