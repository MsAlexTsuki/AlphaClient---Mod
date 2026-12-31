package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsEvent {
 private final FpsEventType type; private final String detail; private final long timestamp;
 public FpsEvent(FpsEventType type,String detail,long timestamp){if(type==null)throw new IllegalArgumentException("type");this.type=type;this.detail=detail==null?"":detail;this.timestamp=timestamp;}
 public FpsEventType getType(){return type;} public String getDetail(){return detail;} public long getTimestamp(){return timestamp;}
}