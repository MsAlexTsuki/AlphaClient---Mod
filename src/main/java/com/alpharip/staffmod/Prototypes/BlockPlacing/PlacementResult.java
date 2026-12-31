package com.alpharip.staffmod.prototypes.blockplacing;
/** Final decision and explanation. */
public final class PlacementResult  {
    private final PlacementDecision decision;
    private final String ruleId,reason;
    public PlacementResult(PlacementDecision d,String id,String reason) {
        decision=d;
        ruleId=id;
        this.reason=reason;

    }
    public PlacementDecision getDecision() {
        return decision;

    }
    public String getRuleId() {
        return ruleId;

    }
    public String getReason() {
        return reason;

    }

}
