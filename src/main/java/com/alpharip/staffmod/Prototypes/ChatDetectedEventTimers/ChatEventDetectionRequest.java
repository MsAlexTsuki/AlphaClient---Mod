package com.alpharip.staffmod.chatdetectedeventtimers;

/** Chat text and receive timestamp supplied by an external adapter. */
public final class ChatEventDetectionRequest {
    private final String message;
    private final long receivedAtMillis;

    public ChatEventDetectionRequest(String message, long receivedAtMillis) {
        this.message = message;
        this.receivedAtMillis = receivedAtMillis;
    }

    public String getMessage() { return message; }
    public long getReceivedAtMillis() { return receivedAtMillis; }
}
