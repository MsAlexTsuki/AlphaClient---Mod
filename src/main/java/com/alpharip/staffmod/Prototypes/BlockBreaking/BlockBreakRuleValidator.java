package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.ArrayList;
import java.util.List;

/** Validates the identity and executable decision fields of a block-break rule. */
public final class BlockBreakRuleValidator {
    public BlockBreakRuleValidation validate(BlockBreakRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule is required.");
            return new BlockBreakRuleValidation(errors);
        }
        if (!hasText(rule.getId())) {
            errors.add("Rule ID is required.");
        }
        if (rule.getPriority() < -100000 || rule.getPriority() > 100000) {
            errors.add("Rule priority is outside the supported range.");
        }
        if (rule.getDecision() == null) {
            errors.add("Rule decision is required.");
        }
        if (!hasText(rule.getReason())) {
            errors.add("Rule reason is required.");
        }
        return new BlockBreakRuleValidation(errors);
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
