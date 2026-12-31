package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable structural validation output. */
public final class FlyValidation {
    private final List<String> issues;

    public FlyValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(issues == null
                ? new ArrayList<String>() : new ArrayList<String>(issues));
    }
    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
