package com.alpharip.staffmod.prototypes.breakreminder;

/** Immutable record of a reminder shown or dismissed. */
public final class BreakReminderHistoryEntry {
    private final long timestamp;
    private final long elapsedMillis;
    private final String action;

    public BreakReminderHistoryEntry(long timestamp, long elapsedMillis, String action) {
        if (timestamp < 0L || elapsedMillis < 0L) throw new IllegalArgumentException("History times cannot be negative.");
        this.timestamp = timestamp;
        this.elapsedMillis = elapsedMillis;
        this.action = action == null ? "" : action;
    }

    public long getTimestamp() { return timestamp; }
    public long getElapsedMillis() { return elapsedMillis; }
    public String getAction() { return action; }
}
