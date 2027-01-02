package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation report for manager settings. */
public final class ChatManagerSettingsValidation {
    private final List<String> errors;
    public ChatManagerSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }
    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}