package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for an attack restriction rule or rule set. */
public final class AttackRuleValidation {
    private final List<String> errors;

    public AttackRuleValidation(List<String> errors) {
        if (errors == null) {
            throw new IllegalArgumentException("Validation errors are required.");
        }
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public List<String> getErrors() {
        return errors;
    }
}
