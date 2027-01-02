package com.alpharip.staffmod.chathistorysearch;
/** Half-open character range in a matched message. */
public final class ChatSearchHighlight  {
    private final long id;
    private final int start,end;
    public ChatSearchHighlight(long id,int start,int end) {
        if(id<1||start<0||end<start)throw new IllegalArgumentException();
        this.id=id;
        this.start=start;
        this.end=end;
    }
    public long getId() {
        return id;
    }
    public int getStart() {
        return start;
    }
    public int getEnd() {
        return end;
    }
}
