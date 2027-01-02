package com.alpharip.staffmod.chathistory;

/** Immutable operation result with an optional affected entry. */
public final class ChatHistoryResult {
    private final ChatHistoryResultCode code;
    private final String message;
    private final ChatHistoryEntry entry;

    public ChatHistoryResult(ChatHistoryResultCode code, String message, ChatHistoryEntry entry) {
        if (code == null) throw new IllegalArgumentException("Result code must not be null.");
        this.code = code;
        this.message = message == null ? "" : message;
        this.entry = entry;
    }

    public ChatHistoryResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public ChatHistoryEntry getEntry() { return entry; }
    public boolean isSuccessful() {
        return code == ChatHistoryResultCode.CAPTURED || code == ChatHistoryResultCode.UPDATED
            || code == ChatHistoryResultCode.CLEARED;
    }
}