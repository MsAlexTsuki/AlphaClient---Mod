package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionResult {
    public final AttackDecision decision;
    public final AttackBlockReason reason;
    public final String ruleId, message;
    public final AttackRestrictionRecord record;
    public AttackRestrictionResult(AttackDecision d, AttackBlockReason r, String id, String m, AttackRestrictionRecord rec) {
        decision=d;
        reason=r;
        ruleId=id;
        message=m;
        record=rec;
    }
    public boolean isBlocked() {
        return decision==AttackDecision.BLOCK;
    }
}
