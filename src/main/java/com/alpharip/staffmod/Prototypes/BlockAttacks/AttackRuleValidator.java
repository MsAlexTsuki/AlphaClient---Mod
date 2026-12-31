package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.List;

/** Validates the identity, decision and explanation of an attack rule. */
public final class AttackRuleValidator {
    public AttackRuleValidation validate(AttackRestrictionRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule is required.");
            return new AttackRuleValidation(errors);
        }

        if (rule.getId() == null || rule.getId().trim().isEmpty()) {
            errors.add("Rule ID is required.");
        }
        if (rule.getDecision() == null) {
            errors.add("Decision is required.");
        }
        if (rule.getReason() == null || rule.getReason().trim().isEmpty()) {
            errors.add("Reason is required.");
        }
        return new AttackRuleValidation(errors);
    }
}
