package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.Collections;
import java.util.List;

/** Imports a complete rule set only after every rule has passed validation. */
public final class UseRuleImportService {
    private final UseRuleSetValidator validator = new UseRuleSetValidator();

    public List<String> importSet(UseRuleSet ruleSet, UseRuleRegistry registry) {
        if (registry == null) {
            return Collections.singletonList("Rule registry required.");
        }

        List<String> errors = validator.validate(ruleSet);
        if (!errors.isEmpty()) {
            return errors;
        }
        return registry.replaceAll(ruleSet.getRules()).getErrors();
    }
}
