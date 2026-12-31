package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionRuleSet {
    private final List<AttackRestrictionRule>rules;
    public AttackRestrictionRuleSet(List<AttackRestrictionRule>r) {
        rules=Collections.unmodifiableList(new ArrayList<AttackRestrictionRule>(r));
    }
    public List<AttackRestrictionRule>getRules() {
        return rules;
    }
}
