package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Validates profile metadata and every contained rule, including duplicate IDs. */
public final class DropProfileValidator {
    public List<String> validate(DropProfile profile) {
        List<String> errors = new ArrayList<String>();
        if (profile == null) {
            errors.add("Profile required");
            return errors;
        }
        if (profile.getId().trim().isEmpty()) {
            errors.add("Profile ID required");
        }
        if (profile.getName().trim().isEmpty()) {
            errors.add("Profile name required");
        }

        Set<String> ids = new HashSet<String>();
        DropRuleValidator validator = new DropRuleValidator();
        for (DropRule rule : profile.getRules()) {
            DropRuleValidation validation = validator.validate(rule);
            errors.addAll(validation.getErrors());
            if (rule != null && rule.getId() != null && !ids.add(rule.getId())) {
                errors.add("Duplicate rule ID: " + rule.getId());
            }
        }
        return java.util.Collections.unmodifiableList(errors);
    }
}
