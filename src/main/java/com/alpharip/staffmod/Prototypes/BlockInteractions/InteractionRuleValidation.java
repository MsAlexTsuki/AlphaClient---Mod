package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for interaction rules and rule sets. */
public final class InteractionRuleValidation {
    private final List<String> errors;

    public InteractionRuleValidation(List<String> errors) {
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
