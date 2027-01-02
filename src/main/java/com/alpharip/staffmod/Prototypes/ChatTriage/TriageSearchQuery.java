package com.alpharip.staffmod.chattriage;
public final class TriageSearchQuery {
    private final String text,sender;
    private final TriageLane lane;
    private final long from,to;
    private final int limit;
    public TriageSearchQuery(String text,String sender,TriageLane lane,long from,long to,int limit) {
        if(from<0L||to<from||limit<1)throw new IllegalArgumentException("Invalid search range or limit");
        this.text=text==null?"":text;
        this.sender=sender==null?"":sender;
        this.lane=lane;
        this.from=from;
        this.to=to;
        this.limit=limit;
    }
    public String getText() {
        return text;
    }
    public String getSender() {
        return sender;
    }
    public TriageLane getLane() {
        return lane;
    }
    public long getFrom() {
        return from;
    }
    public long getTo() {
        return to;
    }
    public int getLimit() {
        return limit;
    }
}
