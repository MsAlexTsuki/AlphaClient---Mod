package com.alpharip.staffmod.prototypes.breakreminder;

/** One configuration validation issue. */
public final class BreakReminderSettingsIssue {
    private final String field;
    private final String message;

    public BreakReminderSettingsIssue(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() { return field; }
    public String getMessage() { return message; }
}
