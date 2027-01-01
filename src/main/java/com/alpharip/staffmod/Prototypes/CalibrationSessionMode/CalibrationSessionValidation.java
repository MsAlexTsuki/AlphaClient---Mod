package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation diagnostics. */
public final class CalibrationSessionValidation {
    private final List<String> issues;
    public CalibrationSessionValidation(List<String> issues) {
        this.issues = Collections.unmodifiableList(new ArrayList<String>(issues));
    }
    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}