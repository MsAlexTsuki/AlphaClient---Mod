package com.alpharip.staffmod.askmentorbutton;
public final class MentorRequestEvent {
    public enum Type { CREATED, CLAIMED, ANSWERED, CLOSED }
    private final Type type; private final String requestId; private final long timestamp;
    public MentorRequestEvent(Type type,String requestId,long timestamp){this.type=type;this.requestId=requestId;this.timestamp=timestamp;}
    public Type getType(){return type;} public String getRequestId(){return requestId;} public long getTimestamp(){return timestamp;}
}