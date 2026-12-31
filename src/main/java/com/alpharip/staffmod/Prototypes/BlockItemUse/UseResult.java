package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseResult {
    private final UseDecision decision;
    private final UseReason reason;
    private final String rule, message;
    public UseResult(UseDecision d, UseReason r, String id, String m) {
        decision=d;
        reason=r;
        rule=id;
        message=m;
    }
    public UseDecision getDecision() {
        return decision;
    }
    public UseReason getReason() {
        return reason;
    }
    public String getRule() {
        return rule;
    }
    public String getMessage() {
        return message;
    }
    public boolean isAllowed() {
        return decision==UseDecision.ALLOW;
    }
}
