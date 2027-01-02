package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ChatTimerHudSettingsValidation {
    private final List<String> errors;
    public ChatTimerHudSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }
    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
