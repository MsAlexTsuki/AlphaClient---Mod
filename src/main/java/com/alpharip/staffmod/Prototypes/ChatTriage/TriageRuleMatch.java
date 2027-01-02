package com.alpharip.staffmod.chattriage;
public final class TriageRuleMatch {
    private final TriageRule rule;
    private final int start,end;
    public TriageRuleMatch(TriageRule rule,int start,int end) {
        this.rule=rule;
        this.start=start;
        this.end=end;
    }
    public TriageRule getRule() {
        return rule;
    }
    public int getStart() {
        return start;
    }
    public int getEnd() {
        return end;
    }
}
