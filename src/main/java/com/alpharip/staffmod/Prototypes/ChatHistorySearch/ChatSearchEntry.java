package com.alpharip.staffmod.chathistorysearch;
/** Immutable searchable projection of a transcript entry. */
public final class ChatSearchEntry  {
    private final long id,timestamp;
    private final String text,source,sender;
    private final boolean pinned;
    public ChatSearchEntry(long id,String text,String source,String sender,long timestamp,boolean pinned) {
        if(id<1||text==null||timestamp<0)throw new IllegalArgumentException("Invalid entry.");
        this.id=id;
        this.text=text;
        this.source=source==null?"":source;
        this.sender=sender==null?"":sender;
        this.timestamp=timestamp;
        this.pinned=pinned;
    }
    public long getId() {
        return id;
    }
    public String getText() {
        return text;
    }
    public String getSource() {
        return source;
    }
    public String getSender() {
        return sender;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public boolean isPinned() {
        return pinned;
    }
}
