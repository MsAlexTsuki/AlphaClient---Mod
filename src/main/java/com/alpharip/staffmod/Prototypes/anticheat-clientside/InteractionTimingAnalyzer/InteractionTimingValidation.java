package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation diagnostics for a timing snapshot and its settings. */
public final class InteractionTimingValidation {
    private final List<String> issues;

    public InteractionTimingValidation(List<String> issues) {
        this.issues = issues == null ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
