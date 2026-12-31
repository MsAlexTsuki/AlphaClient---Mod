package com.alpharip.staffmod.staffops.ideas;

/** Caller-supplied packet metric observation and expected baseline. */
public final class PacketAnomalyEvent {
    private final String playerId;
    private final String packetType;
    private final long observedValue;
    private final long expectedValue;
    private final long timestampMillis;

    public PacketAnomalyEvent(
            String playerId,
            String packetType,
            long observedValue,
            long expectedValue,
            long timestampMillis) {
        if (playerId == null || playerId.trim().isEmpty()
                || packetType == null || packetType.trim().isEmpty()
                || observedValue < 0L || expectedValue < 0L || timestampMillis < 0L) {
            throw new IllegalArgumentException("Invalid packet observation.");
        }
        this.playerId = playerId.trim();
        this.packetType = packetType.trim();
        this.observedValue = observedValue;
        this.expectedValue = expectedValue;
        this.timestampMillis = timestampMillis;
    }

    public String getPlayerId() { return playerId; }
    public String getPacketType() { return packetType; }
    public long getObservedValue() { return observedValue; }
    public long getExpectedValue() { return expectedValue; }
    public long getTimestampMillis() { return timestampMillis; }
    public long getAbsoluteDeviation() {
        return observedValue >= expectedValue
                ? observedValue - expectedValue
                : expectedValue - observedValue;
    }
}
