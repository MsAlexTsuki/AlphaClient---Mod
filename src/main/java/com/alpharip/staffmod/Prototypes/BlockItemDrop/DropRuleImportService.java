package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.List;

/** Imports a complete rule set only after every rule has passed validation. */
public final class DropRuleImportService {
    public List<String> importSet(DropRuleSet ruleSet, DropRuleRegistry registry) {
        if (registry == null) {
            return java.util.Collections.singletonList("Rule registry required");
        }

        List<String> errors = new DropRuleSetValidator().validate(ruleSet);
        if (!errors.isEmpty()) {
            return errors;
        }

        DropRuleValidation replacement = registry.replaceAll(ruleSet.getRules());
        return replacement.getErrors();
    }
}
