package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation status and diagnostics. */
public final class VehicleMovementValidation {
    private final List<VehicleMovementIssue> issues;

    public VehicleMovementValidation(List<VehicleMovementIssue> issues) {
        this.issues = Collections.unmodifiableList(
                new ArrayList<VehicleMovementIssue>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<VehicleMovementIssue> getIssues() { return issues; }
}
