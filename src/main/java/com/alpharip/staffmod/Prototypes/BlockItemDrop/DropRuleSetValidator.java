package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Validates an imported rule set and rejects duplicate rule identifiers. */
public final class DropRuleSetValidator {
    public List<String> validate(DropRuleSet ruleSet) {
        List<String> errors = new ArrayList<String>();
        if (ruleSet == null) {
            errors.add("Rule set required");
            return errors;
        }
        if (ruleSet.getId() == null || ruleSet.getId().trim().isEmpty()) {
            errors.add("Rule set ID required");
        }

        Set<String> ids = new HashSet<String>();
        DropRuleValidator validator = new DropRuleValidator();
        for (DropRule rule : ruleSet.getRules()) {
            errors.addAll(validator.validate(rule).getErrors());
            if (rule != null && rule.getId() != null && !ids.add(rule.getId())) {
                errors.add("Duplicate rule ID: " + rule.getId());
            }
        }
        return java.util.Collections.unmodifiableList(errors);
    }
}
