package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.List;

/** Validates rule identity, decision and meaningful match criteria. */
public final class InteractionRuleValidator {
    public InteractionRuleValidation validate(InteractionRule rule) {
        List<String> errors = new ArrayList<String>();

        if (rule == null) {
            errors.add("Rule required");
            return new InteractionRuleValidation(errors);
        }

        if (blank(rule.getId())) {
            errors.add("Rule ID required");
        }
        if (blank(rule.getName())) {
            errors.add("Rule name required");
        }
        if (rule.getAction() == null) {
            errors.add("Action required");
        }
        if (rule.getDecision() == null) {
            errors.add("Decision required");
        }

        validateOptional(errors, rule.getActorId(), "Actor ID");
        validateOptional(errors, rule.getGroup(), "Group");
        validateOptional(errors, rule.getWorld(), "World");
        validateOptional(errors, rule.getDimension(), "Dimension");
        validateOptional(errors, rule.getBlockId(), "Block ID");
        validateOptional(errors, rule.getRegionId(), "Region ID");

        boolean scoped = hasText(rule.getActorId())
                || hasText(rule.getGroup())
                || hasText(rule.getWorld())
                || hasText(rule.getDimension())
                || hasText(rule.getBlockId())
                || hasText(rule.getRegionId());
        if (!scoped) {
            errors.add("At least one meaningful matching condition is required");
        }

        return new InteractionRuleValidation(errors);
    }

    private void validateOptional(List<String> errors, String value, String field) {
        if (value != null && value.trim().isEmpty()) {
            errors.add(field + " must not be blank");
        }
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean blank(String value) {
        return !hasText(value);
    }
}
