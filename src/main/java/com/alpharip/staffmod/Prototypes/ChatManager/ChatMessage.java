package com.alpharip.staffmod.chatmanager;

/** Immutable normalized chat message passed through the module pipeline. */
public final class ChatMessage {
    private final String id;
    private final String text;
    private final String sender;
    private final String source;
    private final long timestamp;

    public ChatMessage(String id, String text, String sender, String source, long timestamp) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Message id is required.");
        if (text == null) throw new IllegalArgumentException("Message text is required.");
        if (timestamp < 0L) throw new IllegalArgumentException("Timestamp cannot be negative.");
        this.id = id.trim();
        this.text = text;
        this.sender = sender == null ? "" : sender;
        this.source = source == null ? "" : source;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public String getSender() { return sender; }
    public String getSource() { return source; }
    public long getTimestamp() { return timestamp; }
}