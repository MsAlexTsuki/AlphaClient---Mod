package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings validation result with separate errors and warnings. */
public final class BlockCounterValidation {
    private final List<String> errors;
    private final List<String> warnings;

    public BlockCounterValidation(List<String> errors, List<String> warnings) {
        if (errors == null || warnings == null) {
            throw new IllegalArgumentException("Validation errors and warnings are required.");
        }
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
        this.warnings = Collections.unmodifiableList(new ArrayList<String>(warnings));
    }

    public List<String> getErrors() {
        return errors;
    }

    public List<String> getWarnings() {
        return warnings;
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
