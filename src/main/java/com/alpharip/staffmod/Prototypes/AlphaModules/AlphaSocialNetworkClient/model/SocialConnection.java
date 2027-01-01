package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model;

/** Immutable state record for one logical social service. */
public final class SocialConnection {
    private final String serviceId;
    private final SocialConnectionState state;
    private final long changedAt;
    private final String detail;

    public SocialConnection(String serviceId, SocialConnectionState state, long changedAt, String detail) {
        if (serviceId == null || serviceId.trim().isEmpty()) throw new IllegalArgumentException("serviceId is required");
        if (state == null) throw new IllegalArgumentException("state is required");
        this.serviceId = serviceId;
        this.state = state;
        this.changedAt = changedAt;
        this.detail = detail == null ? "" : detail;
    }

    public String getServiceId() { return serviceId; }
    public SocialConnectionState getState() { return state; }
    public long getChangedAt() { return changedAt; }
    public String getDetail() { return detail; }

    public SocialConnection withState(SocialConnectionState next, long timestamp, String nextDetail) {
        return new SocialConnection(serviceId, next, timestamp, nextDetail);
    }
}
