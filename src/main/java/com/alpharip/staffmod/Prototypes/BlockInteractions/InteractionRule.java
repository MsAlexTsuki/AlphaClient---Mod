package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRule {
    private final String id, name, actorId, group, world, dimension, blockId, regionId, reason;
    private final InteractionAction action;
    private final InteractionDecision decision;
    private final int priority;
    private final boolean enabled;
    InteractionRule(String id, String name, String actor, String group, String world, String dim, String block, String region, InteractionAction action, InteractionDecision decision, int priority, boolean enabled, String reason) {
        this.id=id;
        this.name=name;
        actorId=actor;
        this.group=group;
        this.world=world;
        dimension=dim;
        blockId=block;
        regionId=region;
        this.action=action;
        this.decision=decision;
        this.priority=priority;
        this.enabled=enabled;
        this.reason=reason;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getActorId() {
        return actorId;
    }
    public String getGroup() {
        return group;
    }
    public String getWorld() {
        return world;
    }
    public String getDimension() {
        return dimension;
    }
    public String getBlockId() {
        return blockId;
    }
    public String getRegionId() {
        return regionId;
    }
    public InteractionAction getAction() {
        return action;
    }
    public InteractionDecision getDecision() {
        return decision;
    }
    public int getPriority() {
        return priority;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public String getReason() {
        return reason;
    }
}
