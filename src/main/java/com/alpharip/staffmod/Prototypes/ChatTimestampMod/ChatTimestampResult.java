package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampResult {
    private final ChatTimestampResultCode code;
    private final String message;
    private final String output;
    public ChatTimestampResult(ChatTimestampResultCode code, String message, String output) {
        if (code == null) throw new IllegalArgumentException("code");
        this.code=code; this.message=message == null ? "" : message; this.output=output;
    }
    public ChatTimestampResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public String getOutput() { return output; }
    public boolean isPrefixed() { return code == ChatTimestampResultCode.PREFIXED; }
}
