package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation report for cheat-sheet input. */
public final class FormattingValidation {
    private final List<String> errors;

    public FormattingValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(
                errors == null ? Collections.<String>emptyList() : errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
