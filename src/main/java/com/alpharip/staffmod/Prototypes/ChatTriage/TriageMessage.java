package com.alpharip.staffmod.chattriage;
public final class TriageMessage {
    private final String id, text, sender, source;
    private final TriageLane lane;
    private final long timestamp;
    public TriageMessage(String id, String text, String sender, String source, TriageLane lane, long timestamp) {
        if (id == null || id.trim().isEmpty() || text == null || lane == null || timestamp < 0L)
        throw new IllegalArgumentException("Message identity, text, lane and non-negative timestamp are required");
        this.id=id;
        this.text=text;
        this.sender=sender == null ? "" : sender;
        this.source=source == null ? "" : source;
        this.lane=lane;
        this.timestamp=timestamp;
    }
    public String getId() {
        return id;
    }
    public String getText() {
        return text;
    }
    public String getSender() {
        return sender;
    }
    public String getSource() {
        return source;
    }
    public TriageLane getLane() {
        return lane;
    }
    public long getTimestamp() {
        return timestamp;
    }
}
