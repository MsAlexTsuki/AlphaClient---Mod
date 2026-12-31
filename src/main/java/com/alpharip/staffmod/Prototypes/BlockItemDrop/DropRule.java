package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRule {
    private final String id, name, actorId, group, world, dimension, itemId, region, reason;
    private final DropItemCategory category;
    private final DropGameMode gameMode;
    private final DropAction action;
    private final DropCause cause;
    private final DropDecision decision;
    private final int minAmount, maxAmount, priority;
    private final boolean enabled;
    DropRule(String id, String name, String actor, String group, String world, String dim, String item, String region, DropItemCategory cat, DropGameMode mode, DropAction action, DropCause cause, DropDecision decision, int min, int max, int priority, boolean enabled, String reason) {
        this.id=id;
        this.name=name;
        actorId=actor;
        this.group=group;
        this.world=world;
        dimension=dim;
        itemId=item;
        this.region=region;
        category=cat;
        gameMode=mode;
        this.action=action;
        this.cause=cause;
        this.decision=decision;
        minAmount=min;
        maxAmount=max;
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
    public String getItemId() {
        return itemId;
    }
    public String getRegion() {
        return region;
    }
    public DropItemCategory getCategory() {
        return category;
    }
    public DropGameMode getGameMode() {
        return gameMode;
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
    public int getMinAmount() {
        return minAmount;
    }
    public int getMaxAmount() {
        return maxAmount;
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
