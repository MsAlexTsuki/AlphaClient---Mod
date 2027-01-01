package com.alpharip.staffmod.Prototypes.CallWheel;

/** Describes a selected callout before delivery is attempted. */
public final class CallWheelAction {
    private final String calloutId, message;
    private final CalloutCategory category;
    private final long createdAt;
    public CallWheelAction(Callout callout, long createdAt) {
        if (callout == null || !callout.isEnabled() || createdAt < 0L) throw new IllegalArgumentException("Enabled callout and valid time required");
        this.calloutId = callout.getId(); this.message = callout.getMessage();
        this.category = callout.getCategory(); this.createdAt = createdAt;
    }
    public String getCalloutId() { return calloutId; }
    public String getMessage() { return message; }
    public CalloutCategory getCategory() { return category; }
    public long getCreatedAt() { return createdAt; }
}