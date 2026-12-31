package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionQuery {
    public final AttackDecision decision;
    public final AttackType type;
    public final String playerId;
    public AttackRestrictionQuery(AttackDecision d, AttackType t, String p) {
        decision=d;
        type=t;
        playerId=p==null?"":p;
    }
}
