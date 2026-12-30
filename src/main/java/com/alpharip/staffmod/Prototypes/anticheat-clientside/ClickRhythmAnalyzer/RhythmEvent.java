package com.alpharip.staffmod.clickrhythmanalyzer;
/** Local diagnostic record; not telemetry. */
public final class RhythmEvent {private final RhythmEventType type;private final String sessionId,message;private final long timestampMillis;public RhythmEvent(RhythmEventType t,String id,String m,long at){type=t;sessionId=id;message=m;timestampMillis=at;}public RhythmEventType getType(){return type;}public String getSessionId(){return sessionId;}public String getMessage(){return message;}public long getTimestampMillis(){return timestampMillis;}}
