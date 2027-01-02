package com.alpharip.staffmod.chatmentionalerts;

/** Immutable manager settings for mention processing and bounded history. */
public final class ChatMentionAlertSettings {
    private final boolean enabled;
    private final boolean caseSensitiveByDefault;
    private final boolean allowMultipleAlertsPerMessage;
    private final int maxRules;
    private final int maxAlerts;
    private final int maxMessageLength;
    public ChatMentionAlertSettings(boolean enabled, boolean caseSensitiveByDefault,
            boolean allowMultipleAlertsPerMessage, int maxRules, int maxAlerts, int maxMessageLength) {
        this.enabled = enabled;
        this.caseSensitiveByDefault = caseSensitiveByDefault;
        this.allowMultipleAlertsPerMessage = allowMultipleAlertsPerMessage;
        this.maxRules = maxRules;
        this.maxAlerts = maxAlerts;
        this.maxMessageLength = maxMessageLength;
    }
    public static ChatMentionAlertSettings defaults() {
        return new ChatMentionAlertSettings(true, false, true, 256, 2000, 12000);
    }
    public boolean isEnabled() { return enabled; }
    public boolean isCaseSensitiveByDefault() { return caseSensitiveByDefault; }
    public boolean isAllowMultipleAlertsPerMessage() { return allowMultipleAlertsPerMessage; }
    public int getMaxRules() { return maxRules; }
    public int getMaxAlerts() { return maxAlerts; }
    public int getMaxMessageLength() { return maxMessageLength; }
}