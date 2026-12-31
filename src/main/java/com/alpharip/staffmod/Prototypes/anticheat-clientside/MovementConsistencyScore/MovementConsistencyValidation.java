package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation state and diagnostics. */
public final class MovementConsistencyValidation {
    private final List<String> messages;
    public MovementConsistencyValidation(List<String> messages) {
        List<String> copy = messages == null ? new ArrayList<String>() : new ArrayList<String>(messages);
        this.messages = Collections.unmodifiableList(copy);
    }
    public boolean isValid() { return messages.isEmpty(); }
    public List<String> getMessages() { return messages; }
}
