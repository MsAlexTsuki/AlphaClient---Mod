package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result. */
public final class BudgetValidationResult {
    private final List<BudgetValidationIssue> issues;

    public BudgetValidationResult(List<BudgetValidationIssue> issues) {
        this.issues = Collections.unmodifiableList(new ArrayList<BudgetValidationIssue>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<BudgetValidationIssue> getIssues() { return issues; }
}
