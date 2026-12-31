package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Immutable filter criteria for attack restriction history queries. */
public final class AttackRestrictionQuery {
    public final AttackDecision decision;
    public final AttackType type;
    public final String playerId;

    public AttackRestrictionQuery(AttackDecision decision, AttackType type, String playerId) {
        this.decision = decision;
        this.type = type;
        this.playerId = playerId == null ? "" : playerId.trim();
    }
}
