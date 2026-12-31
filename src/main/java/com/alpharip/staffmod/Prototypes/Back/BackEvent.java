package com.alpharip.staffmod.Prototypes.Back;
public final class BackEvent {
 private final BackEventType type; private final String recordId,message; private final long timestamp;
 public BackEvent(BackEventType type,String recordId,String message,long timestamp){if(type==null)throw new IllegalArgumentException("type");this.type=type;this.recordId=recordId==null?"":recordId;this.message=message==null?"":message;this.timestamp=timestamp;}
 public BackEventType getType(){return type;} public String getRecordId(){return recordId;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;}
}