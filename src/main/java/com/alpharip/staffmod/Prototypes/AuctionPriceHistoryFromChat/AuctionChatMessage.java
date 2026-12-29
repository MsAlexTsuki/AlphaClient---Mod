package com.alpharip.staffmod.auctionpricehistory;

/** Immutable chat input supplied by a future client adapter. */
public final class AuctionChatMessage {
    private final String text;
    private final long timestamp;
    public AuctionChatMessage(String text, long timestamp) {
        if (text == null) throw new IllegalArgumentException("text is required");
        this.text = text; this.timestamp = timestamp;
    }
    public String getText() { return text; }
    public long getTimestamp() { return timestamp; }
}
