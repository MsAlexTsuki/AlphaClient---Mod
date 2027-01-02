package com.alpharip.staffmod.chatmentionalerts;

/** Immutable location of a matched mention token in the original message. */
public final class MentionMatch {
    private final String ruleId;
    private final String token;
    private final int start;
    private final int end;
    private final MentionAlertType alertType;
    private final int priority;
    public MentionMatch(String ruleId, String token, int start, int end,
                        MentionAlertType alertType, int priority) {
        if (ruleId == null || token == null || start < 0 || end <= start || alertType == null)
            throw new IllegalArgumentException("Invalid mention match.");
        this.ruleId = ruleId;
        this.token = token;
        this.start = start;
        this.end = end;
        this.alertType = alertType;
        this.priority = priority;
    }
    public String getRuleId() { return ruleId; }
    public String getToken() { return token; }
    public int getStart() { return start; }
    public int getEnd() { return end; }
    public MentionAlertType getAlertType() { return alertType; }
    public int getPriority() { return priority; }
}