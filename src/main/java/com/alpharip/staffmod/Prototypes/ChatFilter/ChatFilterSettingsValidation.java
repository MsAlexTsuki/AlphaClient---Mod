package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable report describing all invalid filter settings. */
public final class ChatFilterSettingsValidation {
    private final List<String> errors;

    public ChatFilterSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
