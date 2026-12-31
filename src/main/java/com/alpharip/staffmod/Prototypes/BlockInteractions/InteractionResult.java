package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionResult {
    private final InteractionDecision decision;
    private final InteractionReason reason;
    private final String ruleId, message;
    public InteractionResult(InteractionDecision d, InteractionReason r, String id, String m) {
        decision=d;
        reason=r;
        ruleId=id;
        message=m;
    }
    public InteractionDecision getDecision() {
        return decision;
    }
    public InteractionReason getReason() {
        return reason;
    }
    public String getRuleId() {
        return ruleId;
    }
    public String getMessage() {
        return message;
    }
    public boolean isAllowed() {
        return decision==InteractionDecision.ALLOW;
    }
}
