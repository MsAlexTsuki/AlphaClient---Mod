package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Validates complete item-use rule sets and rejects duplicate rule IDs. */
public final class UseRuleSetValidator {
    public List<String> validate(UseRuleSet ruleSet) {
        List<String> errors = new ArrayList<String>();
        if (ruleSet == null) {
            errors.add("Rule set required");
            return errors;
        }
        if (ruleSet.getId() == null || ruleSet.getId().trim().isEmpty()) {
            errors.add("Rule set ID required");
        }

        Set<String> ids = new HashSet<String>();
        UseRuleValidator validator = new UseRuleValidator();
        for (UseRule rule : ruleSet.getRules()) {
            errors.addAll(validator.validate(rule).getErrors());
            if (rule != null && rule.getId() != null && !ids.add(rule.getId())) {
                errors.add("Duplicate rule ID: " + rule.getId());
            }
        }
        return java.util.Collections.unmodifiableList(errors);
    }
}
