package com.alpharip.staffmod.chatwordfilter;
public final class WordFilterRecordQuery {
    private final String text,sender,source; private final long from,to; private final int limit;
    public WordFilterRecordQuery(String text,String sender,String source,long from,long to,int limit){this.text=text;this.sender=sender;this.source=source;this.from=from;this.to=to;this.limit=limit;}
    public String getText(){return text;} public String getSender(){return sender;} public String getSource(){return source;}
    public long getFrom(){return from;} public long getTo(){return to;} public int getLimit(){return limit;}
}