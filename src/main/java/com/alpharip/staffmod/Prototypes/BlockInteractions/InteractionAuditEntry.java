package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionAuditEntry {
    private final String eventId, actorId, blockId, world, ruleId, message;
    private final long timestamp;
    private final InteractionAction action;
    private final InteractionDecision decision;
    private final InteractionReason reason;
    private final int x, y, z;
    public InteractionAuditEntry(InteractionContext c, InteractionResult r) {
        eventId=c.getEventId();
        actorId=c.getActor().getId();
        blockId=c.getTarget().getBlockId();
        world=c.getTarget().getWorld();
        x=c.getTarget().getX();
        y=c.getTarget().getY();
        z=c.getTarget().getZ();
        timestamp=c.getTimestamp();
        action=c.getAction();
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
    public String getBlockId() {
        return blockId;
    }
    public String getWorld() {
        return world;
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
    public InteractionAction getAction() {
        return action;
    }
    public InteractionDecision getDecision() {
        return decision;
    }
    public InteractionReason getReason() {
        return reason;
    }
    public String getRuleId() {
        return ruleId;
    }
    public String getMessage() {
        return message;
    }
}
