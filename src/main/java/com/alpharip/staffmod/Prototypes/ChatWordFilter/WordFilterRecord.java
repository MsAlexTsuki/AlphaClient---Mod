package com.alpharip.staffmod.chatwordfilter;
public final class WordFilterRecord {
    private final long timestamp; private final String sender,source,text,ruleId,action;
    public WordFilterRecord(long timestamp,String sender,String source,String text,String ruleId,String action){this.timestamp=timestamp;this.sender=sender;this.source=source;this.text=text;this.ruleId=ruleId;this.action=action;}
    public long getTimestamp(){return timestamp;} public String getSender(){return sender;} public String getSource(){return source;}
    public String getText(){return text;} public String getRuleId(){return ruleId;} public String getAction(){return action;}
}