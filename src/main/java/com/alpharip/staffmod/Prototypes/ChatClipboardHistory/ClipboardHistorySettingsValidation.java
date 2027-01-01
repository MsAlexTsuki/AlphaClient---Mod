package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings-validation report. */
public final class ClipboardHistorySettingsValidation {
    private final List<String> errors;

    public ClipboardHistorySettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
