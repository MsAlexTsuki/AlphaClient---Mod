package com.alpharip.staffmod.chatmentionalerts;

/** Explicit caller-supplied chat input; no chat listener is implied. */
public final class MentionDetectionRequest {
    private final String messageId;
    private final String text;
    private final String sender;
    private final String source;
    private final long timestamp;
    public MentionDetectionRequest(String messageId, String text, String sender, String source, long timestamp) {
        if (messageId == null || messageId.trim().isEmpty() || text == null || timestamp < 0L)
            throw new IllegalArgumentException("Message id, text and non-negative timestamp are required.");
        this.messageId = messageId.trim();
        this.text = text;
        this.sender = sender == null ? "" : sender;
        this.source = source == null ? "" : source;
        this.timestamp = timestamp;
    }
    public String getMessageId() { return messageId; }
    public String getText() { return text; }
    public String getSender() { return sender; }
    public String getSource() { return source; }
    public long getTimestamp() { return timestamp; }
}