package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownHistoryEntry {
    private final String context;
    private final long timestamp;
    private final long durationMillis;

    public RodCooldownHistoryEntry(String context, long timestamp, long durationMillis) {
        this.context = context == null || context.trim().isEmpty() ? "Unknown" : context.trim();
        this.timestamp = timestamp;
        this.durationMillis = durationMillis;
    }
    public String getContext() { return context; }
    public long getTimestamp() { return timestamp; }
    public long getDurationMillis() { return durationMillis; }
}
