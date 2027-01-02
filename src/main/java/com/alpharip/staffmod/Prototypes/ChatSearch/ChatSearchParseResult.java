package com.alpharip.staffmod.chatsearch;

public final class ChatSearchParseResult {
    private final ChatSearchStatus status;
    private final ChatSearchQuery query;
    private final String message;

    private ChatSearchParseResult(ChatSearchStatus status, ChatSearchQuery query, String message) {
        this.status = status;
        this.query = query;
        this.message = message == null ? "" : message;
    }

    public static ChatSearchParseResult success(ChatSearchQuery query) {
        return new ChatSearchParseResult(ChatSearchStatus.SUCCESS, query, "");
    }

    public static ChatSearchParseResult failure(ChatSearchStatus status, String message) {
        return new ChatSearchParseResult(status, null, message);
    }

    public ChatSearchStatus getStatus() { return status; }
    public ChatSearchQuery getQuery() { return query; }
    public String getMessage() { return message; }
    public boolean isSuccess() { return status == ChatSearchStatus.SUCCESS; }
}