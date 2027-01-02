package com.alpharip.staffmod.chattimerhud;
public final class ChatTimerHudResult {
    private final ChatTimerHudResultCode code;
    private final String message;
    private final ChatTimerHudSnapshot snapshot;
    public ChatTimerHudResult(ChatTimerHudResultCode code, String message,
            ChatTimerHudSnapshot snapshot) {
        if (code == null) throw new IllegalArgumentException("code");
        this.code = code;
        this.message = message == null ? "" : message;
        this.snapshot = snapshot;
    }
    public ChatTimerHudResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public ChatTimerHudSnapshot getSnapshot() { return snapshot; }
    public boolean isSuccess() { return code == ChatTimerHudResultCode.SUCCESS; }
}
