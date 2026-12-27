package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

/** Ephemeral input to analysis. Message text is not copied into warning history. */
public final class PhishingMessageContext {
    private final String messageId;
    private final String senderId;
    private final String text;
    private final boolean senderTrusted;
    private final long receivedAt;

    public PhishingMessageContext(String messageId, String senderId, String text,
                                  boolean senderTrusted, long receivedAt) {
        if (text == null) throw new IllegalArgumentException("message text is required");
        if (receivedAt < 0L) throw new IllegalArgumentException("receivedAt must be non-negative");
        this.messageId = clean(messageId);
        this.senderId = clean(senderId);
        this.text = text;
        this.senderTrusted = senderTrusted;
        this.receivedAt = receivedAt;
    }

    private static String clean(String value) { return value == null ? "" : value.trim(); }
    public String getMessageId() { return messageId; }
    public String getSenderId() { return senderId; }
    public String getText() { return text; }
    public boolean isSenderTrusted() { return senderTrusted; }
    public long getReceivedAt() { return receivedAt; }
}
