package com.alpharip.staffmod.Prototypes.AimAnalyzer;
/** Immutable local event; no event bus or external delivery is attached. */
public final class AimEvent {
 private final AimEventType type; private final long timestampMillis; private final String sourceId; private final int affectedCount;
 public AimEvent(AimEventType type,long timestampMillis,String sourceId,int affectedCount){this.type=type;this.timestampMillis=timestampMillis;this.sourceId=sourceId;this.affectedCount=affectedCount;}
 public AimEventType getType(){return type;} public long getTimestampMillis(){return timestampMillis;}
 public String getSourceId(){return sourceId;} public int getAffectedCount(){return affectedCount;}
}