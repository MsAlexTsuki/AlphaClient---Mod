package com.alpharip.staffmod.chathistory;

/** Explicit result of selecting an entry by its stable ID. */
public final class ChatHistorySelection {
    private final boolean found;
    private final ChatHistoryEntry entry;

    private ChatHistorySelection(boolean found, ChatHistoryEntry entry) {
        this.found = found;
        this.entry = entry;
    }

    public static ChatHistorySelection found(ChatHistoryEntry entry) {
        return new ChatHistorySelection(entry != null, entry);
    }

    public static ChatHistorySelection missing() { return new ChatHistorySelection(false, null); }
    public boolean isFound() { return found; }
    public ChatHistoryEntry getEntry() { return entry; }
}