package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionRecord {
    public final long sequence, timestamp;
    public final String attackerId, targetId, ruleId, reason;
    public final AttackType type;
    public final AttackDecision decision;
    public AttackRestrictionRecord(long sequence, AttackContext c, AttackDecision d, String ruleId, String reason) {
        this.sequence=sequence;
        this.timestamp=c.timestamp;
        this.attackerId=c.attackerId;
        this.targetId=c.targetId;
        this.type=c.type;
        this.decision=d;
        this.ruleId=ruleId;
        this.reason=reason;
    }
}
