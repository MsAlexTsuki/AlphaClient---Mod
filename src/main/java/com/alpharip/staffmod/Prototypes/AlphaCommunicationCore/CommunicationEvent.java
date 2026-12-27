package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

public final class CommunicationEvent {
    private final CommunicationEventType type;
    private final CommunicationMessage message;
    private final String detail;
    private final long occurredAt;

    public CommunicationEvent(CommunicationEventType type, CommunicationMessage message, String detail) {
        if (type == null) throw new IllegalArgumentException("type is required");
        this.type = type;
        this.message = message;
        this.detail = detail == null ? "" : detail;
        this.occurredAt = System.currentTimeMillis();
    }

    public CommunicationEventType getType() { return type; }
    public CommunicationMessage getMessage() { return message; }
    public String getDetail() { return detail; }
    public long getOccurredAt() { return occurredAt; }
}
