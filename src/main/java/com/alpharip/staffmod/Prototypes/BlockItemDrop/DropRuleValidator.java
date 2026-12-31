package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.List;

/** Validates rule metadata, amount ranges and meaningful match criteria. */
public final class DropRuleValidator {
    public DropRuleValidation validate(DropRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule required");
            return new DropRuleValidation(errors);
        }

        requireText(errors, rule.getId(), "Rule ID required");
        requireText(errors, rule.getName(), "Rule name required");
        if (rule.getDecision() == null) {
            errors.add("Decision required");
        }
        if (rule.getMinAmount() < 1 || rule.getMaxAmount() < rule.getMinAmount()) {
            errors.add("Invalid amount range");
        }

        validateOptionalText(errors, rule.getActorId(), "Actor ID");
        validateOptionalText(errors, rule.getGroup(), "Group");
        validateOptionalText(errors, rule.getWorld(), "World");
        validateOptionalText(errors, rule.getDimension(), "Dimension");
        validateOptionalText(errors, rule.getItemId(), "Item ID");
        validateOptionalText(errors, rule.getRegion(), "Region");

        if (!hasMatchCondition(rule)) {
            errors.add("At least one match condition is required");
        }
        return new DropRuleValidation(errors);
    }

    private boolean hasMatchCondition(DropRule rule) {
        return hasText(rule.getActorId())
                || hasText(rule.getGroup())
                || hasText(rule.getWorld())
                || hasText(rule.getDimension())
                || hasText(rule.getItemId())
                || hasText(rule.getRegion())
                || rule.getCategory() != null
                || rule.getGameMode() != null
                || rule.getAction() != null
                || rule.getCause() != null;
    }

    private void requireText(List<String> errors, String value, String message) {
        if (!hasText(value)) {
            errors.add(message);
        }
    }

    private void validateOptionalText(List<String> errors, String value, String field) {
        if (value != null && value.trim().isEmpty()) {
            errors.add(field + " must not be blank");
        }
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
