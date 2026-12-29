package com.alpharip.staffmod.autocommandsonjoin;

public final class AutoCommandEvent {
 private final AutoCommandEventType type;private final String serverKey,detail;private final long timestamp;
 public AutoCommandEvent(AutoCommandEventType t,String s,String d,long time){type=t;serverKey=s;detail=d==null?"":d;timestamp=time;}
 public AutoCommandEventType getType(){return type;}public String getServerKey(){return serverKey;}public String getDetail(){return detail;}public long getTimestamp(){return timestamp;}
}