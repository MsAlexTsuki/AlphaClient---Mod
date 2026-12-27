package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model;

/** Immutable local event for observers and future UI adapters. */
public final class SocialClientEvent {
    private final SocialClientEventType type;
    private final String serviceId;
    private final String requestId;
    private final long timestamp;
    private final String detail;

    public SocialClientEvent(SocialClientEventType type, String serviceId, String requestId, long timestamp, String detail) {
        if (type == null) throw new IllegalArgumentException("type is required");
        this.type = type;
        this.serviceId = serviceId;
        this.requestId = requestId;
        this.timestamp = timestamp;
        this.detail = detail == null ? "" : detail;
    }

    public SocialClientEventType getType() { return type; }
    public String getServiceId() { return serviceId; }
    public String getRequestId() { return requestId; }
    public long getTimestamp() { return timestamp; }
    public String getDetail() { return detail; }
}
