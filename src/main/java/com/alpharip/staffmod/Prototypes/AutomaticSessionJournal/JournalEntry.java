package com.alpharip.staffmod.automaticsessionjournal;

public final class JournalEntry { private final String id,sessionId,description; private final JournalEventType type; private final long timestamp; public JournalEntry(String i,String s,JournalEventType t,String d,long time){id=i;sessionId=s;type=t;description=d;timestamp=time;} public String getId(){return id;} public String getSessionId(){return sessionId;} public JournalEventType getType(){return type;} public String getDescription(){return description;} public long getTimestamp(){return timestamp;} }
