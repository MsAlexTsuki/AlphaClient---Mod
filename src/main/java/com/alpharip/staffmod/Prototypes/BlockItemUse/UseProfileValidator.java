package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Validates profile metadata and every contained rule. */
public final class UseProfileValidator {
    public List<String> validate(UseProfile profile) {
        List<String> errors = new ArrayList<String>();
        if (profile == null) {
            errors.add("Profile is required.");
            return errors;
        }
        if (blank(profile.getId())) errors.add("Profile ID is required.");
        if (blank(profile.getName())) errors.add("Profile name is required.");

        Set<String> ids = new HashSet<String>();
        UseRuleValidator ruleValidator = new UseRuleValidator();
        for (UseRule rule : profile.getRules()) {
            UseRuleValidation validation = ruleValidator.validate(rule);
            errors.addAll(validation.getErrors());
            if (rule != null && !blank(rule.getId()) && !ids.add(rule.getId())) {
                errors.add("Duplicate rule ID in profile: " + rule.getId());
            }
        }
        return errors;
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
