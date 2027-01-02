package com.alpharip.staffmod.chatmanager;

/** Immutable result for registration, state and manager operations. */
public final class ChatManagerResult {
    private final ChatManagerResultCode code;
    private final String message;
    public ChatManagerResult(ChatManagerResultCode code, String message) {
        if (code == null) throw new IllegalArgumentException("Result code is required.");
        this.code = code;
        this.message = message == null ? "" : message;
    }
    public ChatManagerResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public boolean isSuccess() { return code == ChatManagerResultCode.SUCCESS; }
}