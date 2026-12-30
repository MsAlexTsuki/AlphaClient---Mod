package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable structural diagnostics for a first-hit observation snapshot. */
public final class FirstHitReactionTimeValidation {
    private final List<String> issues;

    public FirstHitReactionTimeValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(
                issues == null ? new ArrayList<String>() : new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
