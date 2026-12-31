package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Optional criteria for querying the local message history. */
public final class CommunicationMessageFilter {
    private final CommunicationChannel channel;
    private final CommunicationMessageType type;
    private final String text;
    private final long afterTimestamp;

    public CommunicationMessageFilter(CommunicationChannel channel,
            CommunicationMessageType type, String text, long afterTimestamp) {
        this.channel = channel;
        this.type = type;
        this.text = text == null ? "" : text.trim().toLowerCase();
        this.afterTimestamp = afterTimestamp;
    }

    public boolean matches(CommunicationMessage message) {
        if (message == null) return false;
        if (channel != null && channel != message.getChannel()) return false;
        if (type != null && type != message.getType()) return false;
        if (message.getCreatedAt() < afterTimestamp) return false;
        return text.isEmpty() || message.getContent().toLowerCase().contains(text)
                || message.getSender().getDisplayName().toLowerCase().contains(text);
    }

    public static CommunicationMessageFilter all() {
        return new CommunicationMessageFilter(null, null, "", 0L);
    }
}
