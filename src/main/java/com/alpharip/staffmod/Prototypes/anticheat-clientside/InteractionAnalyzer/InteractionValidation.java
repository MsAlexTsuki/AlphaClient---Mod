package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable structural validation outcome. */
public final class InteractionValidation {
    private final List<String> issues;

    public InteractionValidation(List<String> issues) {
        this.issues = issues == null
                ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(issues));
    }

    public boolean isValid() {
        return issues.isEmpty();
    }

    public List<String> getIssues() {
        return issues;
    }
}
