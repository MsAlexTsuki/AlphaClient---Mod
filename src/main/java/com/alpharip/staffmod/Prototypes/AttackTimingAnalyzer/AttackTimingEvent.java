package com.alpharip.staffmod.attacktiminganalyzer;
public final class AttackTimingEvent {
    public enum Type { RECORDED, CLEARED }
    private final Type type;private final long timestamp;private final int retainedCount;
    public AttackTimingEvent(Type type,long timestamp,int retainedCount){this.type=type;this.timestamp=timestamp;this.retainedCount=retainedCount;}
    public Type getType(){return type;} public long getTimestamp(){return timestamp;} public int getRetainedCount(){return retainedCount;}
}
