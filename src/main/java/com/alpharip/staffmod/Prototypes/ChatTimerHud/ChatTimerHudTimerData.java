package com.alpharip.staffmod.chattimerhud;
/** Read-only timer data supplied by an existing timer system or adapter. */
public final class ChatTimerHudTimerData {
    private final String id;
    private final String name;
    private final String source;
    private final long startedAtMillis;
    private final long durationMillis;
    private final long endAtMillis;
    private final long pausedRemainingMillis;
    private final ChatTimerHudTimerState state;
    public ChatTimerHudTimerData(String id, String name, String source,
            long startedAtMillis, long durationMillis, long endAtMillis,
            long pausedRemainingMillis, ChatTimerHudTimerState state) {
        if (blank(id) || blank(name) || startedAtMillis < 0L || durationMillis < 0L
                || endAtMillis < 0L || pausedRemainingMillis < 0L || state == null) {
            throw new IllegalArgumentException("Invalid timer data");
        }
        this.id = id;
        this.name = name;
        this.source = source == null ? "" : source;
        this.startedAtMillis = startedAtMillis;
        this.durationMillis = durationMillis;
        this.endAtMillis = endAtMillis;
        this.pausedRemainingMillis = pausedRemainingMillis;
        this.state = state;
    }
    private static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public long getDurationMillis() { return durationMillis; }
    public long getEndAtMillis() { return endAtMillis; }
    public long getPausedRemainingMillis() { return pausedRemainingMillis; }
    public ChatTimerHudTimerState getState() { return state; }
    public long getRemainingMillis(long nowMillis) {
        if (state == ChatTimerHudTimerState.PAUSED) return pausedRemainingMillis;
        if (state == ChatTimerHudTimerState.EXPIRED || nowMillis >= endAtMillis) return 0L;
        if (nowMillis < 0L && endAtMillis > Long.MAX_VALUE + nowMillis)
            return Long.MAX_VALUE;
        return endAtMillis - nowMillis;
    }
}
