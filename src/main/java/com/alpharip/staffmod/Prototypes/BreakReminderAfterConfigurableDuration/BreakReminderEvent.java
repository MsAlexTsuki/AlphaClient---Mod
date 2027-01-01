package com.alpharip.staffmod.prototypes.breakreminder;

/** Immutable event payload for adapters and observers. */
public final class BreakReminderEvent {
    private final BreakReminderEventType type;
    private final long timestamp;
    private final String message;

    public BreakReminderEvent(BreakReminderEventType type, long timestamp, String message) {
        if (type == null || timestamp < 0L) throw new IllegalArgumentException("Event type and timestamp are required.");
        this.type = type;
        this.timestamp = timestamp;
        this.message = message == null ? "" : message;
    }

    public BreakReminderEventType getType() { return type; }
    public long getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
}
