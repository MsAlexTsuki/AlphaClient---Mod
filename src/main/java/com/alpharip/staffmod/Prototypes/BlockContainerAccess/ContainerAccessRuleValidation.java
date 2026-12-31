package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for container-access rules and rule sets. */
public final class ContainerAccessRuleValidation {
    private final List<String> errors;

    public ContainerAccessRuleValidation(List<String> errors) {
        if (errors == null) {
            throw new IllegalArgumentException("Validation errors are required.");
        }
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public List<String> getErrors() {
        return errors;
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
