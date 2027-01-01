package com.alpharip.staffmod.chatdetectedeventtimers;

/** Immutable local settings with bounded message and timer capacities. */
public final class ChatEventTimerSettings {
    private final boolean enabled, retainSourceMessage;
    private final int maximumTimers, maximumMessageLength;

    public ChatEventTimerSettings(boolean enabled, boolean retainSourceMessage,
            int maximumTimers, int maximumMessageLength) {
        if (maximumTimers < 1 || maximumTimers > 1000
                || maximumMessageLength < 1 || maximumMessageLength > 32767)
            throw new IllegalArgumentException("Settings are outside supported limits");
        this.enabled = enabled;
        this.retainSourceMessage = retainSourceMessage;
        this.maximumTimers = maximumTimers;
        this.maximumMessageLength = maximumMessageLength;
    }

    public static ChatEventTimerSettings defaults() {
        return new ChatEventTimerSettings(true, false, 100, 2000);
    }

    public boolean isEnabled() { return enabled; }
    public boolean isRetainSourceMessage() { return retainSourceMessage; }
    public int getMaximumTimers() { return maximumTimers; }
    public int getMaximumMessageLength() { return maximumMessageLength; }
}
