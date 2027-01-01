package com.alpharip.staffmod.chatdetectedeventtimers;

/** Immutable countdown record with optional source-message retention. */
public final class ChatEventTimer {
    private final String name;
    private final long startedAtMillis, durationMillis, endAtMillis;
    private final String sourceMessage;

    public ChatEventTimer(String name, long startedAtMillis, long durationMillis,
            long endAtMillis, String sourceMessage) {
        if (name == null || name.trim().isEmpty() || durationMillis < 0L)
            throw new IllegalArgumentException("Invalid timer");
        this.name = name.trim();
        this.startedAtMillis = startedAtMillis;
        this.durationMillis = durationMillis;
        this.endAtMillis = endAtMillis;
        this.sourceMessage = sourceMessage;
    }

    public String getName() { return name; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public long getDurationMillis() { return durationMillis; }
    public long getEndAtMillis() { return endAtMillis; }
    public String getSourceMessage() { return sourceMessage; }

    public long getRemainingMillis(long now) {
        if (now >= endAtMillis) return 0L;
        if (now < 0L && endAtMillis > Long.MAX_VALUE + now) return Long.MAX_VALUE;
        return endAtMillis - now;
    }

    public boolean isExpired(long now) { return now >= endAtMillis; }
}
