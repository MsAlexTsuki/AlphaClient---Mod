package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRule {
    private final String id, name, actor, group, item, world, dimension, region, target, reason;
    private final UseItemCategory category;
    private final UseGameMode mode;
    private final UseAction action;
    private final UseHand hand;
    private final UsePhase phase;
    private final UseTargetType targetType;
    private final UseDecision decision;
    private final int min, max, priority;
    private final boolean enabled;
    UseRule(String id, String name, String actor, String group, String item, String world, String dimension, String region, String target, UseItemCategory category, UseGameMode mode, UseAction action, UseHand hand, UsePhase phase, UseTargetType targetType, UseDecision decision, int min, int max, int priority, boolean enabled, String reason) {
        this.id=id;
        this.name=name;
        this.actor=actor;
        this.group=group;
        this.item=item;
        this.world=world;
        this.dimension=dimension;
        this.region=region;
        this.target=target;
        this.category=category;
        this.mode=mode;
        this.action=action;
        this.hand=hand;
        this.phase=phase;
        this.targetType=targetType;
        this.decision=decision;
        this.min=min;
        this.max=max;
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
    public String getActor() {
        return actor;
    }
    public String getGroup() {
        return group;
    }
    public String getItem() {
        return item;
    }
    public String getWorld() {
        return world;
    }
    public String getDimension() {
        return dimension;
    }
    public String getRegion() {
        return region;
    }
    public String getTarget() {
        return target;
    }
    public UseItemCategory getCategory() {
        return category;
    }
    public UseGameMode getMode() {
        return mode;
    }
    public UseAction getAction() {
        return action;
    }
    public UseHand getHand() {
        return hand;
    }
    public UsePhase getPhase() {
        return phase;
    }
    public UseTargetType getTargetType() {
        return targetType;
    }
    public UseDecision getDecision() {
        return decision;
    }
    public int getMin() {
        return min;
    }
    public int getMax() {
        return max;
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
