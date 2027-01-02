package com.alpharip.staffmod.chatsearch;

public final class ChatSearchEntry {
    private final long id;
    private final String text;
    private final String sender;
    private final String channel;
    private final long timestamp;

    public ChatSearchEntry(long id, String text, String sender, String channel, long timestamp) {
        if (id < 0L) throw new IllegalArgumentException("id must not be negative");
        if (text == null) throw new IllegalArgumentException("text must not be null");
        if (timestamp < 0L) throw new IllegalArgumentException("timestamp must not be negative");
        this.id = id;
        this.text = text;
        this.sender = sender == null ? "" : sender;
        this.channel = channel == null ? "" : channel;
        this.timestamp = timestamp;
    }

    public long getId() { return id; }
    public String getText() { return text; }
    public String getSender() { return sender; }
    public String getChannel() { return channel; }
    public long getTimestamp() { return timestamp; }
}