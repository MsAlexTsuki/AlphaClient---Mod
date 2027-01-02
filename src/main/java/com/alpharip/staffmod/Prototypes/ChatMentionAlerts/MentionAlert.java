package com.alpharip.staffmod.chatmentionalerts;

/** Immutable alert record generated for a detected mention. */
public final class MentionAlert {
    private final long id;
    private final long timestamp;
    private final String messageId;
    private final String sender;
    private final String source;
    private final String ruleId;
    private final String token;
    private final MentionAlertType type;
    private final int start;
    private final int end;
    public MentionAlert(long id, long timestamp, String messageId, String sender, String source,
                        String ruleId, String token, MentionAlertType type, int start, int end) {
        if (id < 1L || timestamp < 0L || messageId == null || ruleId == null || token == null || type == null
                || start < 0 || end <= start) throw new IllegalArgumentException("Invalid alert data.");
        this.id = id;
        this.timestamp = timestamp;
        this.messageId = messageId;
        this.sender = sender == null ? "" : sender;
        this.source = source == null ? "" : source;
        this.ruleId = ruleId;
        this.token = token;
        this.type = type;
        this.start = start;
        this.end = end;
    }
    public long getId() { return id; }
    public long getTimestamp() { return timestamp; }
    public String getMessageId() { return messageId; }
    public String getSender() { return sender; }
    public String getSource() { return source; }
    public String getRuleId() { return ruleId; }
    public String getToken() { return token; }
    public MentionAlertType getType() { return type; }
    public int getStart() { return start; }
    public int getEnd() { return end; }
}