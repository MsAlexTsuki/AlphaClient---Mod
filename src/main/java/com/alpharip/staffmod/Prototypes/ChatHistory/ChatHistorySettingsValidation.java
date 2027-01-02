package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings validation report. */
public final class ChatHistorySettingsValidation {
    private final List<String> errors;

    public ChatHistorySettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}