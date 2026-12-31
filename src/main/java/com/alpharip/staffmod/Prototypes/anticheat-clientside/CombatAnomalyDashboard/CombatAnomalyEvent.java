package com.alpharip.staffmod.staffops.ideas;

/** Caller-supplied combat anomaly observation; not an automated cheat verdict. */
public final class CombatAnomalyEvent {
    private final String playerId;
    private final String type;
    private final String details;
    private final long timestampMillis;

    public CombatAnomalyEvent(String playerId, String type, String details, long timestampMillis) {
        if (playerId == null || playerId.trim().isEmpty()
                || type == null || type.trim().isEmpty() || timestampMillis < 0L) {
            throw new IllegalArgumentException("Player, anomaly type and timestamp are required.");
        }
        this.playerId = playerId.trim();
        this.type = type.trim();
        this.details = details == null ? "" : details.trim();
        this.timestampMillis = timestampMillis;
    }

    public String getPlayerId() { return playerId; }
    public String getType() { return type; }
    public String getDetails() { return details; }
    public long getTimestampMillis() { return timestampMillis; }
}
