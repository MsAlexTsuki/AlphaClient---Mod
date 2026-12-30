package com.alpharip.staffmod.clickconsistencianalyzer;

/** Immutable local diagnostic event. */
public final class ClickConsistencyEvent {
 private final ClickConsistencyEventType type;private final String sessionId,message;private final long timestampMillis;
 public ClickConsistencyEvent(ClickConsistencyEventType type,String id,String message,long time){this.type=type;sessionId=id==null?"":id;this.message=message==null?"":message;timestampMillis=time;}
 public ClickConsistencyEventType getType(){return type;}public String getSessionId(){return sessionId;}public String getMessage(){return message;}public long getTimestampMillis(){return timestampMillis;}
}
