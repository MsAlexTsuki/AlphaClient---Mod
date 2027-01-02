package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampRequest {
    private final String formattedMessage;
    private final ChatTimestampMessageType type;
    private final long receivedAtMillis;
    public ChatTimestampRequest(String formattedMessage, ChatTimestampMessageType type, long receivedAtMillis) {
        if (formattedMessage == null || type == null || receivedAtMillis < 0L)
            throw new IllegalArgumentException("Invalid timestamp request");
        this.formattedMessage = formattedMessage; this.type = type; this.receivedAtMillis = receivedAtMillis;
    }
    public String getFormattedMessage() { return formattedMessage; }
    public ChatTimestampMessageType getType() { return type; }
    public long getReceivedAtMillis() { return receivedAtMillis; }
}
