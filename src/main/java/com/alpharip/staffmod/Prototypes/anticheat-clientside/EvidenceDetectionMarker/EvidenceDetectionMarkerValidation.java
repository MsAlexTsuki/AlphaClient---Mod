package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable diagnostics describing the shape of a marker snapshot. */
public final class EvidenceDetectionMarkerValidation {
    private final List<String> issues;

    public EvidenceDetectionMarkerValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(
                issues == null ? new ArrayList<String>() : new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
