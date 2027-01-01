package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable request validation report. */
public final class BreakGlassValidationResult {
    private final List<BreakGlassValidationIssue> issues;

    public BreakGlassValidationResult(List<BreakGlassValidationIssue> issues) {
        this.issues = Collections.unmodifiableList(
                new ArrayList<BreakGlassValidationIssue>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<BreakGlassValidationIssue> getIssues() { return issues; }
}
