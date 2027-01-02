package com.alpharip.staffmod.chatkeywordalerts;

/** One caller-supplied chat line to inspect for configured keyword rules. */
public final class ChatKeywordAlertRequest {
    private final String message;
    private final String sender;
    private final String source;
    private final long timestamp;

    public ChatKeywordAlertRequest(String message, String sender, String source, long timestamp) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message must not be blank.");
        }
        if (timestamp < 0L) {
            throw new IllegalArgumentException("Timestamp must not be negative.");
        }
        this.message = message;
        this.sender = normalize(sender);
        this.source = normalize(source);
        this.timestamp = timestamp;
    }

    private static String normalize(String value) {
        return value == null || value.trim().isEmpty() ? "" : value.trim();
    }

    public String getMessage() { return message; }
    public String getSender() { return sender; }
    public String getSource() { return source; }
    public long getTimestamp() { return timestamp; }
}