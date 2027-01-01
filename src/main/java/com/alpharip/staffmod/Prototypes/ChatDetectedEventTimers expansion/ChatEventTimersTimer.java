package com.alpharip.staffmod.chateventtimersexpansion;

/** Immutable manually managed countdown, including pause/resume state. */
public final class ChatEventTimersTimer {
    private final String name;
    private final long startedAtMillis;
    private final long durationMillis;
    private final long endAtMillis;
    private final long pausedRemainingMillis;
    private final long updatedAtMillis;
    private final ChatEventTimersState state;

    public ChatEventTimersTimer(String name, long startedAtMillis, long durationMillis,
            long endAtMillis, long pausedRemainingMillis, long updatedAtMillis,
            ChatEventTimersState state) {
        if (name == null || name.trim().isEmpty() || startedAtMillis < 0L
                || durationMillis < 0L || endAtMillis < 0L
                || pausedRemainingMillis < 0L || updatedAtMillis < 0L || state == null) {
            throw new IllegalArgumentException("Invalid timer data");
        }
        this.name = name.trim();
        this.startedAtMillis = startedAtMillis;
        this.durationMillis = durationMillis;
        this.endAtMillis = endAtMillis;
        this.pausedRemainingMillis = pausedRemainingMillis;
        this.updatedAtMillis = updatedAtMillis;
        this.state = state;
    }

    public String getName() { return name; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public long getDurationMillis() { return durationMillis; }
    public long getEndAtMillis() { return endAtMillis; }
    public long getPausedRemainingMillis() { return pausedRemainingMillis; }
    public long getUpdatedAtMillis() { return updatedAtMillis; }
    public ChatEventTimersState getState() { return state; }

    public long getRemainingMillis(long nowMillis) {
        if (state == ChatEventTimersState.PAUSED) return pausedRemainingMillis;
        if (state == ChatEventTimersState.EXPIRED || nowMillis >= endAtMillis) return 0L;
        return endAtMillis - nowMillis;
    }

    public boolean isExpired(long nowMillis) {
        return state == ChatEventTimersState.EXPIRED
                || (state == ChatEventTimersState.RUNNING && nowMillis >= endAtMillis);
    }

    public ChatEventTimersState getEffectiveState(long nowMillis) {
        if (state == ChatEventTimersState.PAUSED) return ChatEventTimersState.PAUSED;
        return isExpired(nowMillis) ? ChatEventTimersState.EXPIRED : ChatEventTimersState.RUNNING;
    }

    public ChatEventTimersTimer pause(long nowMillis) {
        if (getEffectiveState(nowMillis) != ChatEventTimersState.RUNNING) {
            throw new IllegalStateException("Only a running timer can be paused");
        }
        long remaining = getRemainingMillis(nowMillis);
        return new ChatEventTimersTimer(name, startedAtMillis, durationMillis,
                endAtMillis, remaining, nowMillis, ChatEventTimersState.PAUSED);
    }

    public ChatEventTimersTimer resume(long nowMillis) {
        if (state != ChatEventTimersState.PAUSED) {
            throw new IllegalStateException("Only a paused timer can be resumed");
        }
        long deadline = safeAdd(nowMillis, pausedRemainingMillis);
        return new ChatEventTimersTimer(name, nowMillis,
                pausedRemainingMillis, deadline, 0L, nowMillis,
                pausedRemainingMillis == 0L
                        ? ChatEventTimersState.EXPIRED : ChatEventTimersState.RUNNING);
    }

    public ChatEventTimersTimer adjust(long nowMillis, long deltaMillis) {
        if (state == ChatEventTimersState.EXPIRED || isExpired(nowMillis)) {
            throw new IllegalStateException("An expired timer cannot be adjusted");
        }
        long remaining = getRemainingMillis(nowMillis);
        long adjusted = safeAdd(remaining, deltaMillis);
        if (adjusted < 0L) adjusted = 0L;
        if (state == ChatEventTimersState.PAUSED) {
            return new ChatEventTimersTimer(name, startedAtMillis, durationMillis,
                    endAtMillis, adjusted, nowMillis,
                    adjusted == 0L ? ChatEventTimersState.EXPIRED : ChatEventTimersState.PAUSED);
        }
        return new ChatEventTimersTimer(name, startedAtMillis, durationMillis,
                safeAdd(nowMillis, adjusted), 0L, nowMillis,
                adjusted == 0L ? ChatEventTimersState.EXPIRED : ChatEventTimersState.RUNNING);
    }

    public static long safeAdd(long first, long second) {
        if (second > 0L && first > Long.MAX_VALUE - second) return Long.MAX_VALUE;
        if (second < 0L && first < Long.MIN_VALUE - second) return Long.MIN_VALUE;
        return first + second;
    }
}
