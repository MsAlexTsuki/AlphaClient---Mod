package com.alpharip.staffmod.chattabs;
public final class ChatTabMessage {
    private final long id,time;
    private final String text,sender,channel;
    public ChatTabMessage(long id,
    String text,
    String sender,
    String channel,
    long time){
        if(id<1||text==null||time<0)throw new IllegalArgumentException("Invalid message");
        this.id=id;
        this.text=text;
        this.sender=sender==null?"":sender;
        this.channel=channel==null?"":channel;
        this.time=time;
    }
    public long getId(){
        return id;
    }
    public String getText(){
        return text;
    }
    public String getSender(){
        return sender;
    }
    public String getChannel(){
        return channel;
    }
    public long getTimestamp(){
        return time;
    }
}
