package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation diagnostics for a snapshot analysis. */
public final class DetectionEventCorrelationValidation {
    private final List<String> messages;

    public DetectionEventCorrelationValidation(List<String> messages) {
        this.messages = Collections.unmodifiableList(new ArrayList<String>(
                messages == null ? Collections.<String>emptyList() : messages));
    }

    public boolean isValid() {
        return messages.isEmpty();
    }

    public List<String> getMessages() {
        return messages;
    }
}
