package com.alpharip.staffmod.chatsearch;

public final class ChatSearchHighlight {
    private final int start;
    private final int end;

    public ChatSearchHighlight(int start, int end) {
        if (start < 0 || end < start) throw new IllegalArgumentException("invalid highlight range");
        this.start = start;
        this.end = end;
    }

    public int getStart() { return start; }
    public int getEnd() { return end; }
}