package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings validation report. */
public final class ChatKeywordAlertSettingsValidation {
    private final List<String> errors;

    public ChatKeywordAlertSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(
                errors == null ? Collections.<String>emptyList() : errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}