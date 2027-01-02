package com.alpharip.staffmod.chatsearch;

public final class ChatSearchHighlight {
    private final ChatSearchField field;
    private final int start;
    private final int end;

    public ChatSearchHighlight(ChatSearchField field, int start, int end) {
        if (field == null) throw new IllegalArgumentException("field is required");
        if (start < 0 || end < start) throw new IllegalArgumentException("invalid highlight range");
        this.field = field;
        this.start = start;
        this.end = end;
    }

    public ChatSearchField getField() { return field; }
    public int getStart() { return start; }
    public int getEnd() { return end; }
}