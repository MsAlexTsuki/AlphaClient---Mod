package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Immutable local settings for the communication prototype. */
public final class CommunicationSettings {
    private final boolean enabled;
    private final boolean notificationsEnabled;
    private final int maximumHistory;

    public CommunicationSettings(boolean enabled, boolean notificationsEnabled, int maximumHistory) {
        this.enabled = enabled;
        this.notificationsEnabled = notificationsEnabled;
        this.maximumHistory = Math.max(1, Math.min(5000, maximumHistory));
    }

    public boolean isEnabled() { return enabled; }
    public boolean areNotificationsEnabled() { return notificationsEnabled; }
    public int getMaximumHistory() { return maximumHistory; }

    public static CommunicationSettings defaults() {
        return new CommunicationSettings(true, true, 250);
    }
}
