package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

/** Caller-supplied identity and execution metadata. Identity is not authentication. */
public final class UtilityExecutionContext {
    private final String actorId;
    private final long requestedAt;
    private final UtilityAccessPolicy accessPolicy;
    public UtilityExecutionContext(String actorId, long requestedAt, UtilityAccessPolicy accessPolicy) {
        this.actorId = UtilityText.require(actorId, "actorId");
        if (requestedAt < 0L) throw new IllegalArgumentException("requestedAt must not be negative");
        if (accessPolicy == null) throw new IllegalArgumentException("accessPolicy is required");
        this.requestedAt = requestedAt; this.accessPolicy = accessPolicy;
    }
    public String getActorId() { return actorId; }
    public long getRequestedAt() { return requestedAt; }
    public UtilityAccessPolicy getAccessPolicy() { return accessPolicy; }
}
