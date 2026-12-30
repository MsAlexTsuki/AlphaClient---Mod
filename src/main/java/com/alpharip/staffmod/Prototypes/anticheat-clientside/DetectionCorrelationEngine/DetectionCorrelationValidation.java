package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation outcome for one correlation snapshot. */
public final class DetectionCorrelationValidation {
    private final List<String> messages;

    public DetectionCorrelationValidation(List<String> messages) {
        this.messages = Collections.unmodifiableList(
                new ArrayList<String>(messages == null
                        ? Collections.<String>emptyList() : messages));
    }

    public boolean isValid() { return messages.isEmpty(); }
    public List<String> getMessages() { return messages; }
}
