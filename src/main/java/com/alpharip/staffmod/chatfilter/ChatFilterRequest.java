package com.alpharip.staffmod.chatfilter;

/** Caller-supplied chat line and optional source metadata for one evaluation. */
public final class ChatFilterRequest {
    private final String text;
    private final String source;
    private final long receivedAt;

    public ChatFilterRequest(String text, String source, long receivedAt) {
        this.text = text;
        this.source = source == null ? "" : source.trim();
        this.receivedAt = receivedAt;
    }

    public String getText() { return text; }
    public String getSource() { return source; }
    public long getReceivedAt() { return receivedAt; }
}
