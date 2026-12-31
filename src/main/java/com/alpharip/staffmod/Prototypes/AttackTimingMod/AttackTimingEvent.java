package com.alpharip.staffmod.attacktimingmod;

/** Local diagnostic record for a visible-state transition. */
public final class AttackTimingEvent {
    private final long sequence;
    private final long timestamp;
    private final AttackTimingEventType type;
    private final AttackTimingStatus previous;
    private final AttackTimingStatus current;

    public AttackTimingEvent(long sequence, long timestamp, AttackTimingEventType type,
                             AttackTimingStatus previous, AttackTimingStatus current) {
        this.sequence = sequence;
        this.timestamp = timestamp;
        this.type = type;
        this.previous = previous;
        this.current = current;
    }

    public long getSequence() { return sequence; }
    public long getTimestamp() { return timestamp; }
    public AttackTimingEventType getType() { return type; }
    public AttackTimingStatus getPrevious() { return previous; }
    public AttackTimingStatus getCurrent() { return current; }
}
