package com.alpharip.staffmod.staffops.ideas;

/** Filters packet observations by player, packet type and time window. */
public final class PacketAnomalyQuery {
    private final String playerId;
    private final String packetType;
    private final long fromMillis;
    private final long toMillis;
    private final int limit;

    public PacketAnomalyQuery(String playerId, String packetType, long fromMillis, long toMillis, int limit) {
        if (fromMillis < 0L || toMillis < fromMillis || limit < 1) {
            throw new IllegalArgumentException("Invalid query range or limit.");
        }
        this.playerId = clean(playerId);
        this.packetType = clean(packetType);
        this.fromMillis = fromMillis;
        this.toMillis = toMillis;
        this.limit = limit;
    }

    public boolean matches(PacketAnomalyEvent event) {
        return event != null
                && (playerId.isEmpty() || playerId.equals(event.getPlayerId()))
                && (packetType.isEmpty() || packetType.equals(event.getPacketType()))
                && event.getTimestampMillis() >= fromMillis
                && event.getTimestampMillis() <= toMillis;
    }

    public int getLimit() { return limit; }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
