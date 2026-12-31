package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable collection of validation diagnostics. */
public final class VelocityAnalysisValidation {
    private final List<VelocityAnalysisIssue> issues;

    public VelocityAnalysisValidation(List<VelocityAnalysisIssue> issues) {
        this.issues = Collections.unmodifiableList(
                new ArrayList<VelocityAnalysisIssue>(issues));
    }
    public boolean isValid() { return issues.isEmpty(); }
    public List<VelocityAnalysisIssue> getIssues() { return issues; }
}
