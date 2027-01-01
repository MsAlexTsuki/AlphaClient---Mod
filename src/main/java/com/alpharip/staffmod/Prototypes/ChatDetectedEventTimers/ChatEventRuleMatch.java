package com.alpharip.staffmod.chatdetectedeventtimers;

/** Match metadata without retaining the original chat message. */
public final class ChatEventRuleMatch {
    private final String ruleId, timerName;
    private final long durationMillis;

    public ChatEventRuleMatch(String ruleId, String timerName, long durationMillis) {
        if (ruleId == null || timerName == null || durationMillis <= 0L)
            throw new IllegalArgumentException("Invalid rule match");
        this.ruleId = ruleId;
        this.timerName = timerName;
        this.durationMillis = durationMillis;
    }

    public String getRuleId() { return ruleId; }
    public String getTimerName() { return timerName; }
    public long getDurationMillis() { return durationMillis; }
}
