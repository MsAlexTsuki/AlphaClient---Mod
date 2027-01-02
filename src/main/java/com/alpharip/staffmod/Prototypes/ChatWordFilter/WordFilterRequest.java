package com.alpharip.staffmod.chatwordfilter;
public final class WordFilterRequest {
    private final String text, source, sender; private final long timestamp;
    public WordFilterRequest(String text,String source,String sender,long timestamp){this.text=text;this.source=source;this.sender=sender;this.timestamp=timestamp;}
    public String getText(){return text;} public String getSource(){return source;} public String getSender(){return sender;} public long getTimestamp(){return timestamp;}
}