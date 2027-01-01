package com.alpharip.staffmod.chatbeacon;

/** Plain chat message input; no Minecraft or network types are required. */
public final class BeaconChatMessage {
    private final String text;
    private final String sender;
    private final long receivedAtMillis;

    public BeaconChatMessage(String text, String sender, long receivedAtMillis) {
        if (text == null || receivedAtMillis < 0L) {
            throw new IllegalArgumentException("Invalid chat message.");
        }
        this.text = text;
        this.sender = sender == null ? "" : sender;
        this.receivedAtMillis = receivedAtMillis;
    }

    public String getText() { return text; }
    public String getSender() { return sender; }
    public long getReceivedAtMillis() { return receivedAtMillis; }
}
