package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation outcome for one teleport-movement analysis request. */
public final class TeleportMovementValidation {
    private final List<TeleportMovementIssue> issues;

    public TeleportMovementValidation(List<TeleportMovementIssue> issues) {
        this.issues = Collections.unmodifiableList(
                new ArrayList<TeleportMovementIssue>(issues));
    }

    public boolean isValid() {
        return issues.isEmpty();
    }

    public List<TeleportMovementIssue> getIssues() {
        return issues;
    }
}
