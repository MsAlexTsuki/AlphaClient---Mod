package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for a block-break rule set. */
public final class BlockBreakRuleValidation {
    public final List<String> errors;

    public BlockBreakRuleValidation(List<String> errors) {
        if (errors == null) {
            throw new IllegalArgumentException("Validation errors are required.");
        }
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
