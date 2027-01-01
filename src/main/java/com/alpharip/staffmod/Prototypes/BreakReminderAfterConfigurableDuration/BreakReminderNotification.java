package com.alpharip.staffmod.prototypes.breakreminder;

/** UI-neutral notification payload. */
public final class BreakReminderNotification {
    private final String title;
    private final String message;
    private final long dueAt;

    public BreakReminderNotification(String title, String message, long dueAt) {
        this.title = title;
        this.message = message;
        this.dueAt = dueAt;
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public long getDueAt() { return dueAt; }
}
