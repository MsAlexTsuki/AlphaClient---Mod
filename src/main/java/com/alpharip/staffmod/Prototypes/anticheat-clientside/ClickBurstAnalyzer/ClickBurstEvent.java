package com.alpharip.staffmod.clickburstanalyzer;

/** Timestamped local diagnostic record; no remote event bus is used. */
public final class ClickBurstEvent {
 private final ClickBurstEventType type; private final String sessionId,message; private final long timestampMillis;
 public ClickBurstEvent(ClickBurstEventType type,String id,String message,long time){this.type=type;sessionId=id==null?"":id;this.message=message==null?"":message;timestampMillis=time;}
 public ClickBurstEventType getType(){return type;} public String getSessionId(){return sessionId;} public String getMessage(){return message;} public long getTimestampMillis(){return timestampMillis;}
}
