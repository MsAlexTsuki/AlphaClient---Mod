package com.alpharip.staffmod.absorptiontimer;

public final class AbsorptionTimerRecord {
    private final long timestamp;
    private final String effectId;
    private final String playerId;
    private final String event;

    public AbsorptionTimerRecord(long timestamp, String effectId, String playerId, String event) {
        this.timestamp = timestamp;
        this.effectId = effectId;
        this.playerId = playerId;
        this.event = event;
    }

    public long getTimestamp() { return timestamp; }
    public String getEffectId() { return effectId; }
    public String getPlayerId() { return playerId; }
    public String getEvent() { return event; }
}