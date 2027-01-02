package com.alpharip.staffmod.chatmanager;

/** Immutable manager-wide processing and retention settings. */
public final class ChatManagerSettings {
    private final boolean enabled;
    private final boolean stopAfterConsume;
    private final boolean retainEvents;
    private final int maxModules;
    private final int maxEvents;
    private final int maxMessageLength;

    public ChatManagerSettings(boolean enabled, boolean stopAfterConsume, boolean retainEvents,
                               int maxModules, int maxEvents, int maxMessageLength) {
        this.enabled = enabled;
        this.stopAfterConsume = stopAfterConsume;
        this.retainEvents = retainEvents;
        this.maxModules = maxModules;
        this.maxEvents = maxEvents;
        this.maxMessageLength = maxMessageLength;
    }

    public static ChatManagerSettings defaults() {
        return new ChatManagerSettings(true, true, true, 64, 2000, 12000);
    }

    public boolean isEnabled() { return enabled; }
    public boolean isStopAfterConsume() { return stopAfterConsume; }
    public boolean isRetainEvents() { return retainEvents; }
    public int getMaxModules() { return maxModules; }
    public int getMaxEvents() { return maxEvents; }
    public int getMaxMessageLength() { return maxMessageLength; }

    public ChatManagerSettings withEnabled(boolean value) {
        return new ChatManagerSettings(value, stopAfterConsume, retainEvents, maxModules, maxEvents, maxMessageLength);
    }
}