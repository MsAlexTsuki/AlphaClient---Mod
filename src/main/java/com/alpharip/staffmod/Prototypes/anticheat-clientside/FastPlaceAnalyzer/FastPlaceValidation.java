package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable diagnostics produced while validating a timestamp snapshot. */
public final class FastPlaceValidation {
    private final List<String> issues;

    public FastPlaceValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(
                issues == null ? new ArrayList<String>() : new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
