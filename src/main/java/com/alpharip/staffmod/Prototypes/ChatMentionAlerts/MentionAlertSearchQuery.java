package com.alpharip.staffmod.chatmentionalerts;

/** Optional filters for mention alert history searches. */
public final class MentionAlertSearchQuery {
    private final String text;
    private final String sender;
    private final String ruleId;
    private final MentionAlertType type;
    private final long fromInclusive;
    private final long toInclusive;
    public MentionAlertSearchQuery(String text, String sender, String ruleId, MentionAlertType type,
                                   long fromInclusive, long toInclusive) {
        if (fromInclusive < 0L || toInclusive < fromInclusive)
            throw new IllegalArgumentException("Invalid time range.");
        this.text = text == null ? "" : text.toLowerCase(java.util.Locale.ROOT);
        this.sender = sender == null ? "" : sender.toLowerCase(java.util.Locale.ROOT);
        this.ruleId = ruleId == null ? "" : ruleId.toLowerCase(java.util.Locale.ROOT);
        this.type = type;
        this.fromInclusive = fromInclusive;
        this.toInclusive = toInclusive;
    }
    public String getText() { return text; }
    public String getSender() { return sender; }
    public String getRuleId() { return ruleId; }
    public MentionAlertType getType() { return type; }
    public long getFromInclusive() { return fromInclusive; }
    public long getToInclusive() { return toInclusive; }
}