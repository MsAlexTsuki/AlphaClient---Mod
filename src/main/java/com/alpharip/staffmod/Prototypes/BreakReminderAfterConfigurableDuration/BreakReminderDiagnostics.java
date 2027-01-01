package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Reports configuration and integration gaps without mutating timer state. */
public final class BreakReminderDiagnostics {
    public List<String> inspect(BreakReminderSettings settings,
                                BreakReminderNotificationSink sink,
                                BreakReminderSettingsStore store,
                                boolean hostSchedulerConnected) {
        List<String> issues = new ArrayList<String>();
        if (settings == null) issues.add("Reminder settings are unavailable.");
        else {
            BreakReminderSettingsValidation validation = new BreakReminderSettingsValidator().validate(settings);
            for (BreakReminderSettingsIssue issue : validation.getIssues()) {
                issues.add(issue.getField() + ": " + issue.getMessage());
            }
        }
        if (sink == null) issues.add("No notification adapter is configured.");
        if (store == null) issues.add("No settings persistence adapter is configured.");
        if (!hostSchedulerConnected) issues.add("No host scheduler is calling the reminder tick method.");
        return Collections.unmodifiableList(issues);
    }
}
