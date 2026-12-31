package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseEventData {
    public final String id, actor, name, item, itemName, target, world, dimension, region;
    public final java.util.Set<String> groups;
    public final UseGameMode mode;
    public final UseItemCategory category;
    public final int amount, metadata, durability, x, y, z;
    public final boolean damaged, effect;
    public final long time;
    public final UseAction action;
    public final UseHand hand;
    public final UsePhase phase;
    public final UseTargetType targetType;
    public UseEventData(String id, String actor, String name, java.util.Set<String> groups, UseGameMode mode, String item, String itemName, UseItemCategory category, int amount, int metadata, int durability, boolean damaged, boolean effect, String target, UseTargetType targetType, String world, String dimension, String region, int x, int y, int z, long time, UseAction action, UseHand hand, UsePhase phase) {
        this.id=id;
        this.actor=actor;
        this.name=name;
        this.groups=groups;
        this.mode=mode;
        this.item=item;
        this.itemName=itemName;
        this.category=category;
        this.amount=amount;
        this.metadata=metadata;
        this.durability=durability;
        this.damaged=damaged;
        this.effect=effect;
        this.target=target;
        this.targetType=targetType;
        this.world=world;
        this.dimension=dimension;
        this.region=region;
        this.x=x;
        this.y=y;
        this.z=z;
        this.time=time;
        this.action=action;
        this.hand=hand;
        this.phase=phase;
    }
}
