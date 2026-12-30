package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable structural validation diagnostics for hit-accuracy counters. */
public final class HitAccuracyValidation {
    private final List<String> issues;

    public HitAccuracyValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(issues == null
                ? new ArrayList<String>() : new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
