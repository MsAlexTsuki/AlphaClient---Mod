package com.alpharip.staffmod.chatkeywordalerts;

/** Immutable limits and global enable state for keyword-alert processing. */
public final class ChatKeywordAlertSettings {
    private final boolean enabled;
    private final int maxRules;
    private final int maxMessageLength;
    private final int maxAlertsPerMessage;
    private final int maxHistoryEntries;

    public ChatKeywordAlertSettings(boolean enabled, int maxRules, int maxMessageLength,
                                    int maxAlertsPerMessage, int maxHistoryEntries) {
        this.enabled = enabled;
        this.maxRules = maxRules;
        this.maxMessageLength = maxMessageLength;
        this.maxAlertsPerMessage = maxAlertsPerMessage;
        this.maxHistoryEntries = maxHistoryEntries;
    }

    public static ChatKeywordAlertSettings defaults() {
        return new ChatKeywordAlertSettings(true, 250, 12000, 10, 1000);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaxRules() { return maxRules; }
    public int getMaxMessageLength() { return maxMessageLength; }
    public int getMaxAlertsPerMessage() { return maxAlertsPerMessage; }
    public int getMaxHistoryEntries() { return maxHistoryEntries; }

    public ChatKeywordAlertSettings withEnabled(boolean value) {
        return new ChatKeywordAlertSettings(value, maxRules, maxMessageLength,
                maxAlertsPerMessage, maxHistoryEntries);
    }
}