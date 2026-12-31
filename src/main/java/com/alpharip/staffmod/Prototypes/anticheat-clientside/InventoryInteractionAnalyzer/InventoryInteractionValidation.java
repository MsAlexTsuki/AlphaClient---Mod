package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation outcome. */
public final class InventoryInteractionValidation {
    private final List<String> messages;
    public InventoryInteractionValidation(List<String> messages) {
        this.messages = messages == null ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(messages));
    }
    public boolean isValid() { return messages.isEmpty(); }
    public List<String> getMessages() { return messages; }
}
