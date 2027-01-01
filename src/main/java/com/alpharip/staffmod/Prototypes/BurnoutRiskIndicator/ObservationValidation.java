package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result for one submitted observation. */
public final class ObservationValidation {
    private final List<String> errors;

    public ObservationValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
