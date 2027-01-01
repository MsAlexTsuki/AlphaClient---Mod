package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation report for reminder settings. */
public final class BreakReminderSettingsValidation {
    private final List<BreakReminderSettingsIssue> issues;

    public BreakReminderSettingsValidation(List<BreakReminderSettingsIssue> issues) {
        this.issues = Collections.unmodifiableList(new ArrayList<BreakReminderSettingsIssue>(issues));
    }

    public boolean isValid() { return issues.isEmpty(); }
    public List<BreakReminderSettingsIssue> getIssues() { return issues; }
}
