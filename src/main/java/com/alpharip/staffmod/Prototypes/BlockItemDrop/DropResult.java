package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropResult {
    private final DropDecision decision;
    private final DropReason reason;
    private final String ruleId, message;
    public DropResult(DropDecision d, DropReason r, String id, String m) {
        decision=d;
        reason=r;
        ruleId=id;
        message=m;
    }
    public DropDecision getDecision() {
        return decision;
    }
    public DropReason getReason() {
        return reason;
    }
    public String getRuleId() {
        return ruleId;
    }
    public String getMessage() {
        return message;
    }
    public boolean isAllowed() {
        return decision==DropDecision.ALLOW;
    }
}
