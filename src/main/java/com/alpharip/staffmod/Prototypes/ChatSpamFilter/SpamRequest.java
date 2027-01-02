package com.alpharip.staffmod.chatspamfilter;

public final class SpamRequest {
    private final String playerId;
    private final String message;
    private final long timestamp;

    public SpamRequest(String playerId, String message, long timestamp) {
        if (playerId == null || playerId.trim().isEmpty()) throw new IllegalArgumentException("playerId is required");
        if (message == null) throw new IllegalArgumentException("message is required");
        if (timestamp < 0L) throw new IllegalArgumentException("timestamp must not be negative");
        this.playerId = playerId.trim();
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getPlayerId() { return playerId; }
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
}