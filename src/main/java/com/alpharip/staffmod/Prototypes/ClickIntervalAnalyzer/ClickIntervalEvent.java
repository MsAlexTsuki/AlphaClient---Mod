package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalEvent {
 private final ClickIntervalEventType type;private final String sessionId,message;private final long timestampMillis;
 public ClickIntervalEvent(ClickIntervalEventType type,String sessionId,String message,long timestampMillis){this.type=type;this.sessionId=sessionId;this.message=message;this.timestampMillis=timestampMillis;}
 public ClickIntervalEventType getType(){return type;}public String getSessionId(){return sessionId;}public String getMessage(){return message;}public long getTimestampMillis(){return timestampMillis;}
}