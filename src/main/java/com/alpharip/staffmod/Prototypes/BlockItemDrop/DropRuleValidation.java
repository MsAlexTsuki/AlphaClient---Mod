package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for item-drop rules and rule sets. */
public final class DropRuleValidation {
    private final List<String> errors;

    public DropRuleValidation(List<String> errors) {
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
