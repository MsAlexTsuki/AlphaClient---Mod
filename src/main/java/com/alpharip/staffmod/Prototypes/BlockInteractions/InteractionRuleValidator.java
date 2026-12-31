package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.List;

public final class InteractionRuleValidator {
    public InteractionRuleValidation validate(InteractionRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule is required.");
            return new InteractionRuleValidation(errors);
        }
        if (blank(rule.getId())) errors.add("Rule ID is required.");
        if (blank(rule.getName())) errors.add("Rule name is required.");
        if (rule.getPriority() < -100000 || rule.getPriority() > 100000) {
            errors.add("Priority is outside the supported range.");
        }
        if (rule.getAction() == null) errors.add("Action is required.");
        if (rule.getDecision() == null) errors.add("Decision is required.");
        if (blank(rule.getReason())) errors.add("A rule explanation is required.");
        boolean hasScope = !blank(rule.getActorId()) || !blank(rule.getGroup())
                || !blank(rule.getWorld()) || !blank(rule.getDimension())
                || !blank(rule.getBlockId()) || !blank(rule.getRegionId());
        if (!hasScope) errors.add("At least one matching condition is required.");
        return new InteractionRuleValidation(errors);
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
