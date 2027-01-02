package com.alpharip.staffmod.chathistory;

/** A transcript entry returned by search with the matching field identified. */
public final class ChatHistoryMatch {
    private final ChatHistoryEntry entry;
    private final boolean textMatched;
    private final boolean sourceMatched;

    public ChatHistoryMatch(ChatHistoryEntry entry, boolean textMatched, boolean sourceMatched) {
        if (entry == null) throw new IllegalArgumentException("Entry must not be null.");
        this.entry = entry;
        this.textMatched = textMatched;
        this.sourceMatched = sourceMatched;
    }

    public ChatHistoryEntry getEntry() { return entry; }
    public boolean isTextMatched() { return textMatched; }
    public boolean isSourceMatched() { return sourceMatched; }
}