package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable structural diagnostics for an analysis request. */
public final class GroundMovementValidation {
    private final List<String> issues;

    public GroundMovementValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(issues == null
                ? new ArrayList<String>() : new ArrayList<String>(issues));
    }
    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
