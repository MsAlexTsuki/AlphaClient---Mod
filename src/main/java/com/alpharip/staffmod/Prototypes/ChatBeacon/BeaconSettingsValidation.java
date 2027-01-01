package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings validation report. */
public final class BeaconSettingsValidation {
    private final List<String> issues;

    public BeaconSettingsValidation(List<String> issues) {
        if (issues == null) {
            throw new IllegalArgumentException("Issues must not be null.");
        }
        this.issues = Collections.unmodifiableList(new ArrayList<String>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<String> getIssues() { return issues; }
}
