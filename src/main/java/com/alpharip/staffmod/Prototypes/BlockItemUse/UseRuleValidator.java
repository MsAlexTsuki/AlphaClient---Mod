package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.List;

/** Validates rule identity, action decision, amount bounds and matching scope. */
public final class UseRuleValidator {
    public UseRuleValidation validate(UseRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule is required.");
            return new UseRuleValidation(errors);
        }
        if (blank(rule.getId())) errors.add("Rule ID is required.");
        if (blank(rule.getName())) errors.add("Rule name is required.");
        if (rule.getDecision() == null) errors.add("Decision is required.");
        if (rule.getMin() < 1 || rule.getMax() < rule.getMin()) {
            errors.add("Item amount range is invalid.");
        }
        if (rule.getPriority() < -100000 || rule.getPriority() > 100000) {
            errors.add("Priority is outside the supported range.");
        }
        if (blank(rule.getReason())) errors.add("Rule explanation is required.");

        boolean hasCriterion = !blank(rule.getActor()) || !blank(rule.getGroup())
                || !blank(rule.getItem()) || !blank(rule.getWorld())
                || !blank(rule.getDimension()) || !blank(rule.getRegion())
                || !blank(rule.getTarget()) || rule.getCategory() != null
                || rule.getMode() != null || rule.getAction() != null
                || rule.getHand() != null || rule.getPhase() != null
                || rule.getTargetType() != null;
        if (!hasCriterion) errors.add("At least one matching criterion is required.");
        return new UseRuleValidation(errors);
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
