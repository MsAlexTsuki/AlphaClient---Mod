package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropAuditEntry {
    private final String eventId, actorId, itemId, world, region, ruleId, message;
    private final long timestamp;
    private final int amount, x, y, z;
    private final DropAction action;
    private final DropCause cause;
    private final DropDecision decision;
    private final DropReason reason;
    public DropAuditEntry(DropContext c, DropResult r) {
        eventId=c.getEventId();
        actorId=c.getActor().getId();
        itemId=c.getItem().getItemId();
        amount=c.getItem().getAmount();
        world=c.getLocation().getWorld();
        region=c.getLocation().getRegion();
        x=c.getLocation().getX();
        y=c.getLocation().getY();
        z=c.getLocation().getZ();
        timestamp=c.getTimestamp();
        action=c.getAction();
        cause=c.getCause();
        decision=r.getDecision();
        reason=r.getReason();
        ruleId=r.getRuleId();
        message=r.getMessage();
    }
    public String getEventId() {
        return eventId;
    }
    public String getActorId() {
        return actorId;
    }
    public String getItemId() {
        return itemId;
    }
    public int getAmount() {
        return amount;
    }
    public String getWorld() {
        return world;
    }
    public String getRegion() {
        return region;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getZ() {
        return z;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public DropAction getAction() {
        return action;
    }
    public DropCause getCause() {
        return cause;
    }
    public DropDecision getDecision() {
        return decision;
    }
    public DropReason getReason() {
        return reason;
    }
    public String getRuleId() {
        return ruleId;
    }
    public String getMessage() {
        return message;
    }
}
