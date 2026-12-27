package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class ReplayEvent {
    private final long sequence;
    private final long timestampMillis;
    private final ReplayEventType type;
    private final String name;
    private final String payload;

    public ReplayEvent(long sequence, long timestampMillis, ReplayEventType type, String name, String payload) {
        if (sequence < 0L || timestampMillis < 0L || type == null) throw new IllegalArgumentException("Invalid replay event");
        this.sequence = sequence;
        this.timestampMillis = timestampMillis;
        this.type = type;
        this.name = name == null ? "" : name;
        this.payload = payload == null ? "" : payload;
    }
    public long getSequence() { return sequence; }
    public long getTimestampMillis() { return timestampMillis; }
    public ReplayEventType getType() { return type; }
    public String getName() { return name; }
    public String getPayload() { return payload; }
}
