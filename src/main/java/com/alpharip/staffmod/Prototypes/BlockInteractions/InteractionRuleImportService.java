package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.Collections;
import java.util.List;

/** Imports a complete rule set only after every rule has passed validation. */
public final class InteractionRuleImportService {
    private final InteractionRuleSetValidator validator =
            new InteractionRuleSetValidator();

    public List<String> importSet(InteractionRuleSet ruleSet, InteractionRuleRegistry registry) {
        if (registry == null) {
            return Collections.singletonList("Rule registry required");
        }

        List<String> errors = validator.validate(ruleSet);
        if (!errors.isEmpty()) {
            return errors;
        }

        return registry.replaceAll(ruleSet.getRules()).getErrors();
    }
}
