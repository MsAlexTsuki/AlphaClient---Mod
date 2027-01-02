package com.alpharip.staffmod.chathistory;

import java.util.Objects;

/** Immutable chat transcript record. */
public final class ChatHistoryEntry {
    private final long id;
    private final String text;
    private final String source;
    private final long timestamp;
    private final boolean pinned;

    public ChatHistoryEntry(long id, String text, String source, long timestamp, boolean pinned) {
        if (id < 1L) throw new IllegalArgumentException("Entry ID must be positive.");
        if (text == null || text.trim().isEmpty()) throw new IllegalArgumentException("Text must not be blank.");
        if (timestamp < 0L) throw new IllegalArgumentException("Timestamp must not be negative.");
        this.id = id;
        this.text = text;
        this.source = source == null ? "" : source;
        this.timestamp = timestamp;
        this.pinned = pinned;
    }

    public long getId() { return id; }
    public String getText() { return text; }
    public String getSource() { return source; }
    public long getTimestamp() { return timestamp; }
    public boolean isPinned() { return pinned; }

    public ChatHistoryEntry withPinned(boolean value) {
        return new ChatHistoryEntry(id, text, source, timestamp, value);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ChatHistoryEntry)) return false;
        ChatHistoryEntry that = (ChatHistoryEntry) other;
        return id == that.id && timestamp == that.timestamp && pinned == that.pinned
            && text.equals(that.text) && source.equals(that.source);
    }

    @Override
    public int hashCode() { return Objects.hash(id, text, source, timestamp, pinned); }
}