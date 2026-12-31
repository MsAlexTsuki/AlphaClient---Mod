package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** A deterministic rule. A matching block rule denies an attack; allow rules can explicitly exempt it. */
public interface AttackRestrictionRule {
    String getId();
    int getPriority();
    boolean isEnabled();
    boolean matches(AttackContext context);
    AttackDecision getDecision();
    String getReason();
}
