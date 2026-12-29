package com.alpharip.staffmod.autotext;

public final class AutoTextEvent {
 private final AutoTextEventType type;private final String entryId,detail;private final long timestamp;
 public AutoTextEvent(AutoTextEventType t,String id,String d,long time){type=t;entryId=id;detail=d==null?"":d;timestamp=time;}
 public AutoTextEventType getType(){return type;}public String getEntryId(){return entryId;}public String getDetail(){return detail;}public long getTimestamp(){return timestamp;}
}