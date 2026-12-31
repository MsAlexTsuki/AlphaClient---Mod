package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalEvent {
 private final AppealReversalEventType type;private final long timestampMillis;private final String recordId;
 public AppealReversalEvent(AppealReversalEventType t,long time,String id){type=t;timestampMillis=time;recordId=id;}
 public AppealReversalEventType getType(){return type;}public long getTimestampMillis(){return timestampMillis;}public String getRecordId(){return recordId;}
}