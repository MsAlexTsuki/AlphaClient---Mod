package com.alpharip.staffmod.chateventtimersexpansion;

/** Immutable limits for manually created timers. */
public final class ChatEventTimersSettings {
    private final int maximumTimers;
    private final int maximumNameLength;
    private final boolean retainExpiredTimers;

    public ChatEventTimersSettings(int maximumTimers, int maximumNameLength,
            boolean retainExpiredTimers) {
        if (maximumTimers < 1 || maximumTimers > 1000
                || maximumNameLength < 1 || maximumNameLength > 128) {
            throw new IllegalArgumentException("Settings are outside supported limits");
        }
        this.maximumTimers = maximumTimers;
        this.maximumNameLength = maximumNameLength;
        this.retainExpiredTimers = retainExpiredTimers;
    }

    public static ChatEventTimersSettings defaults() {
        return new ChatEventTimersSettings(100, 64, true);
    }

    public int getMaximumTimers() { return maximumTimers; }
    public int getMaximumNameLength() { return maximumNameLength; }
    public boolean isRetainExpiredTimers() { return retainExpiredTimers; }
}
