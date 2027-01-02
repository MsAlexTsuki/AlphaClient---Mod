package com.alpharip.staffmod.chattimestampmod;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ChatTimestampSettingsValidation {
    private final List<String> errors;
    public ChatTimestampSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }
    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
