package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation diagnostics for a break-duration snapshot. */
public final class FastBreakValidation {
    private final List<String> issues;

    public FastBreakValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(
                issues == null ? new ArrayList<String>() : new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
