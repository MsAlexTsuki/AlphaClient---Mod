package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.List;

/** Validates the full rule contract before a rule enters the registry. */
public final class ContainerAccessRuleValidator {
    public ContainerAccessRuleValidation validate(ContainerAccessRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Rule is required.");
            return new ContainerAccessRuleValidation(errors);
        }
        if (!hasText(rule.getId())) {
            errors.add("Rule ID is required.");
        }
        if (rule.getPriority() < -100000 || rule.getPriority() > 100000) {
            errors.add("Priority is outside the supported range.");
        }
        if (rule.getDecision() == null || rule.getDecision() == ContainerAccessDecision.ABSTAIN) {
            errors.add("Decision must be ALLOW or DENY.");
        }
        if (rule.getActions().isEmpty()) {
            errors.add("At least one action is required.");
        }
        if (rule.getMessage() == null || rule.getMessage().length() > 240) {
            errors.add("Message must be present and no longer than 240 characters.");
        }
        boolean scoped = !rule.getPlayers().isEmpty()
                || !rule.getGroups().isEmpty()
                || !rule.getRoles().isEmpty()
                || !rule.getTypes().isEmpty()
                || !rule.getWorlds().isEmpty()
                || !rule.getDimensions().isEmpty()
                || !rule.getRegions().isEmpty()
                || rule.isOwnerOnly();
        if (!scoped) {
            errors.add("At least one scope condition is required.");
        }
        return new ContainerAccessRuleValidation(errors);
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
