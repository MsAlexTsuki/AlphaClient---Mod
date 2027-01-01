package com.alpharip.staffmod.prototypes.breakreminder;

/** Events emitted by the reminder engine. */
public enum BreakReminderEventType {
    SESSION_STARTED, SESSION_PAUSED, SESSION_RESUMED, SESSION_STOPPED,
    REMINDER_DUE, REMINDER_SNOOZED, REMINDER_DISMISSED, SETTINGS_CHANGED
}
