package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessEvaluation {
    private final ContainerAccessDecision decision;
    private final ContainerAccessReason reason;
    private final String ruleId, message;
    public ContainerAccessEvaluation(ContainerAccessDecision d, ContainerAccessReason r, String id, String m) {
        decision=d;
        reason=r;
        ruleId=id==null?"":id;
        message=m==null?"":m;
    }
    public ContainerAccessDecision getDecision() {
        return decision;
    }
    public ContainerAccessReason getReason() {
        return reason;
    }
    public String getRuleId() {
        return ruleId;
    }
    public String getMessage() {
        return message;
    }
    public boolean isAllowed() {
        return decision==ContainerAccessDecision.ALLOW;
    }
}
