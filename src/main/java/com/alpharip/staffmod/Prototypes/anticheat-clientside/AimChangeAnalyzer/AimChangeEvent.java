package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Immutable event record; no event bus or external delivery is connected. */
public final class AimChangeEvent {
 private final AimChangeEventType type; private final long timestampMillis; private final String sourceId; private final int count;
 public AimChangeEvent(AimChangeEventType type,long timestampMillis,String sourceId,int count){this.type=type;this.timestampMillis=timestampMillis;this.sourceId=sourceId;this.count=count;}
 public AimChangeEventType getType(){return type;} public long getTimestampMillis(){return timestampMillis;} public String getSourceId(){return sourceId;} public int getCount(){return count;}
}