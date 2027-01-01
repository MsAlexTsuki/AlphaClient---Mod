package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.List;

/** Validates supported timer values and schedule syntax. */
public final class BreakReminderSettingsValidator {
    public BreakReminderSettingsValidation validate(BreakReminderSettings settings) {
        List<BreakReminderSettingsIssue> issues = new ArrayList<BreakReminderSettingsIssue>();
        if (settings == null) {
            issues.add(new BreakReminderSettingsIssue("settings", "Settings are required."));
            return new BreakReminderSettingsValidation(issues);
        }
        if (settings.getIntervalSeconds() < 1 || settings.getIntervalSeconds() > 86400) {
            issues.add(new BreakReminderSettingsIssue("intervalSeconds", "Interval must be between 1 and 86400 seconds."));
        }
        if (settings.getSnoozeSeconds() < 1 || settings.getSnoozeSeconds() > 86400) {
            issues.add(new BreakReminderSettingsIssue("snoozeSeconds", "Snooze must be between 1 and 86400 seconds."));
        }
        if (settings.getMaximumSnoozes() < 0 || settings.getMaximumSnoozes() > 100) {
            issues.add(new BreakReminderSettingsIssue("maximumSnoozes", "Maximum snoozes must be between 0 and 100."));
        }
        try {
            new BreakReminderScheduleParser().parse(settings.getSchedule());
        } catch (IllegalArgumentException exception) {
            issues.add(new BreakReminderSettingsIssue("schedule", exception.getMessage()));
        }
        return new BreakReminderSettingsValidation(issues);
    }
}
