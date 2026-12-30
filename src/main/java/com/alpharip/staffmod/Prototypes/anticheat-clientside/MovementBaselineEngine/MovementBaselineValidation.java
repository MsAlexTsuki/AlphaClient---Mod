package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation outcome. */
public final class MovementBaselineValidation {
    private final boolean valid;
    private final List<String> messages;

    public MovementBaselineValidation(List<String> messages) {
        List<String> copy = messages == null ? new ArrayList<String>() : new ArrayList<String>(messages);
        this.messages = Collections.unmodifiableList(copy);
        this.valid = copy.isEmpty();
    }

    public boolean isValid() { return valid; }
    public List<String> getMessages() { return messages; }
}
