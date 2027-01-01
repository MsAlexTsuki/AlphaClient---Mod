package com.alpharip.staffmod.chateventtimersexpansion;

/** Immutable operation result with an optional affected timer. */
public final class ChatEventTimersResult {
    private final ChatEventTimersResultCode code;
    private final String message;
    private final ChatEventTimersTimer timer;

    public ChatEventTimersResult(ChatEventTimersResultCode code, String message,
            ChatEventTimersTimer timer) {
        if (code == null || message == null) {
            throw new IllegalArgumentException("Result fields cannot be null");
        }
        this.code = code;
        this.message = message;
        this.timer = timer;
    }

    public ChatEventTimersResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public ChatEventTimersTimer getTimer() { return timer; }
    public boolean isSuccessful() { return code == ChatEventTimersResultCode.SUCCESS; }
}
