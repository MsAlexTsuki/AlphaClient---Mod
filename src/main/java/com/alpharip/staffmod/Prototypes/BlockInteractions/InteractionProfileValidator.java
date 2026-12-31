package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates profile metadata and every contained interaction rule. */
public final class InteractionProfileValidator {
    public List<String> validate(InteractionProfile profile) {
        List<String> errors = new ArrayList<String>();
        if (profile == null) {
            errors.add("Profile required");
            return Collections.unmodifiableList(errors);
        }

        if (profile.getId().trim().isEmpty()) {
            errors.add("Profile ID required");
        }
        if (profile.getName().trim().isEmpty()) {
            errors.add("Profile name required");
        }

        InteractionRuleSet ruleSet =
                new InteractionRuleSet(profile.getId(), profile.getRules());
        errors.addAll(new InteractionRuleSetValidator().validate(ruleSet));
        return Collections.unmodifiableList(errors);
    }
}
