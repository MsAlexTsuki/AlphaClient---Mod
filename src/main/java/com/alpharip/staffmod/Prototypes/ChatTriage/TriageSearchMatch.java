package com.alpharip.staffmod.chattriage;
public final class TriageSearchMatch {
    private final TriageMessage message;
    private final int start,end;
    public TriageSearchMatch(TriageMessage message,int start,int end) {
        this.message=message;
        this.start=start;
        this.end=end;
    }
    public TriageMessage getMessage() {
        return message;
    }
    public int getStart() {
        return start;
    }
    public int getEnd() {
        return end;
    }
}
