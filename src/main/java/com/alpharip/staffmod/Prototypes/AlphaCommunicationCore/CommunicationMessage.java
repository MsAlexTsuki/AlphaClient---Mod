package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.Objects;
import java.util.UUID;

/** Immutable message envelope passed through the local communication pipeline. */
public final class CommunicationMessage {
    private final String id;
    private final CommunicationChannel channel;
    private final CommunicationMessageType type;
    private final CommunicationMessagePriority priority;
    private final CommunicationIdentity sender;
    private final String content;
    private final long createdAt;

    public CommunicationMessage(String id, CommunicationChannel channel,
            CommunicationMessageType type, CommunicationMessagePriority priority,
            CommunicationIdentity sender, String content, long createdAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.channel = Objects.requireNonNull(channel, "channel");
        this.type = Objects.requireNonNull(type, "type");
        this.priority = Objects.requireNonNull(priority, "priority");
        this.sender = Objects.requireNonNull(sender, "sender");
        this.content = Objects.requireNonNull(content, "content");
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public CommunicationChannel getChannel() { return channel; }
    public CommunicationMessageType getType() { return type; }
    public CommunicationMessagePriority getPriority() { return priority; }
    public CommunicationIdentity getSender() { return sender; }
    public String getContent() { return content; }
    public long getCreatedAt() { return createdAt; }

    public static String newId() { return UUID.randomUUID().toString(); }
}
