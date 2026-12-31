package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for item-use rules and rule sets. */
public final class UseRuleValidation {
    private final List<String> errors;

    public UseRuleValidation(List<String> errors) {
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
