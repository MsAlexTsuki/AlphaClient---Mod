package com.alpharip.staffmod.prototypes.breakglass;

/** Immutable audit metadata; it never stores credentials or access tokens. */
public final class BreakGlassAuditEntry {
    private final String requestId;
    private final String actorId;
    private final BreakGlassAuditType type;
    private final String detail;
    private final long timestamp;

    public BreakGlassAuditEntry(String requestId, String actorId, BreakGlassAuditType type,
                                String detail, long timestamp) {
        if (blank(requestId) || blank(actorId) || type == null || timestamp < 0L) {
            throw new IllegalArgumentException("audit identity, type and timestamp are required");
        }
        this.requestId = requestId.trim();
        this.actorId = actorId.trim();
        this.type = type;
        this.detail = detail == null ? "" : detail.trim();
        this.timestamp = timestamp;
    }

    public String getRequestId() { return requestId; }
    public String getActorId() { return actorId; }
    public BreakGlassAuditType getType() { return type; }
    public String getDetail() { return detail; }
    public long getTimestamp() { return timestamp; }

    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
