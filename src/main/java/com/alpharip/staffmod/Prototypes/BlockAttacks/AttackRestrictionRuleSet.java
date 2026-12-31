package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable ordered collection of attack restriction rules. */
public final class AttackRestrictionRuleSet {
    private final List<AttackRestrictionRule> rules;

    public AttackRestrictionRuleSet(List<AttackRestrictionRule> rules) {
        if (rules == null) {
            throw new IllegalArgumentException("Rule collection is required");
        }
        this.rules = Collections.unmodifiableList(
                new ArrayList<AttackRestrictionRule>(rules));
    }

    public List<AttackRestrictionRule> getRules() {
        return rules;
    }
}
