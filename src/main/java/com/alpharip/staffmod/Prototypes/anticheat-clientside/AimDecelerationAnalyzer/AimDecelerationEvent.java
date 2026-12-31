package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Immutable local event; no event bus or external delivery is connected. */
public final class AimDecelerationEvent {
 private final AimDecelerationEventType type;private final long timestampMillis;private final String sourceId;private final int count;
 public AimDecelerationEvent(AimDecelerationEventType type,long timestampMillis,String sourceId,int count){this.type=type;this.timestampMillis=timestampMillis;this.sourceId=sourceId;this.count=count;}
 public AimDecelerationEventType getType(){return type;}public long getTimestampMillis(){return timestampMillis;}public String getSourceId(){return sourceId;}public int getCount(){return count;}
}