package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessAuditEntry {
    private final long sequence, timestamp;
    private final String actor, container, type, world, rule, message;
    private final int x, y, z, dimension;
    private final ContainerAccessAction action;
    private final ContainerAccessDecision decision;
    private final ContainerAccessReason reason;
    public ContainerAccessAuditEntry(long seq, ContainerAccessContext c, ContainerAccessEvaluation e) {
        sequence=seq;
        timestamp=c.getTimestamp();
        actor=c.getSubject().getId();
        container=c.getTarget().getId();
        type=c.getTarget().getType();
        world=c.getTarget().getWorld();
        x=c.getTarget().getX();
        y=c.getTarget().getY();
        z=c.getTarget().getZ();
        dimension=c.getTarget().getDimension();
        action=c.getAction();
        decision=e.getDecision();
        reason=e.getReason();
        rule=e.getRuleId();
        message=e.getMessage();
    }
    public long getSequence() {
        return sequence;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public String getActor() {
        return actor;
    }
    public String getContainer() {
        return container;
    }
    public String getType() {
        return type;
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
    public int getDimension() {
        return dimension;
    }
    public ContainerAccessAction getAction() {
        return action;
    }
    public ContainerAccessDecision getDecision() {
        return decision;
    }
    public ContainerAccessReason getReason() {
        return reason;
    }
    public String getRule() {
        return rule;
    }
    public String getMessage() {
        return message;
    }
}
