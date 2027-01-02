package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation outcome for one classification rule. */
public final class TriageRuleValidation {
    private final List<String> errors;

    public TriageRuleValidation(List<String> errors) {
        if (errors == null) {
            throw new IllegalArgumentException("errors");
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