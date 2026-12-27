package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model;

/** Immutable queued operation. Payload is opaque text and is never transmitted by this prototype. */
public final class SocialRequest {
    private final String id;
    private final String serviceId;
    private final SocialRequestType type;
    private final String operation;
    private final String payload;
    private final long createdAt;
    private final SocialRequestStatus status;
    private final int attempts;
    private final long nextAttemptAt;
    private final String lastError;

    public SocialRequest(String id, String serviceId, SocialRequestType type, String operation, String payload,
            long createdAt, SocialRequestStatus status, int attempts, long nextAttemptAt, String lastError) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id is required");
        if (serviceId == null || serviceId.trim().isEmpty()) throw new IllegalArgumentException("serviceId is required");
        if (type == null || status == null) throw new IllegalArgumentException("type and status are required");
        if (operation == null || operation.trim().isEmpty()) throw new IllegalArgumentException("operation is required");
        this.id = id;
        this.serviceId = serviceId;
        this.type = type;
        this.operation = operation;
        this.payload = payload == null ? "" : payload;
        this.createdAt = createdAt;
        this.status = status;
        this.attempts = Math.max(0, attempts);
        this.nextAttemptAt = Math.max(0L, nextAttemptAt);
        this.lastError = lastError == null ? "" : lastError;
    }

    public static SocialRequest queued(String serviceId, SocialRequestType type, String operation, String payload, long now) {
        return new SocialRequest(java.util.UUID.randomUUID().toString(), serviceId, type, operation, payload,
                now, SocialRequestStatus.QUEUED, 0, now, "");
    }

    public String getId() { return id; }
    public String getServiceId() { return serviceId; }
    public SocialRequestType getType() { return type; }
    public String getOperation() { return operation; }
    public String getPayload() { return payload; }
    public long getCreatedAt() { return createdAt; }
    public SocialRequestStatus getStatus() { return status; }
    public int getAttempts() { return attempts; }
    public long getNextAttemptAt() { return nextAttemptAt; }
    public String getLastError() { return lastError; }

    public SocialRequest withStatus(SocialRequestStatus next, int nextAttempts, long retryAt, String error) {
        return new SocialRequest(id, serviceId, type, operation, payload, createdAt, next, nextAttempts, retryAt, error);
    }
}
