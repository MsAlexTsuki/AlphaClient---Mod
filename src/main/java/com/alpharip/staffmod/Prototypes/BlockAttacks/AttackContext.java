package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Immutable facts supplied for one attack decision. */
public final class AttackContext {
    public final String attackerId, targetId, worldId, sourceId;
    public final AttackType type;
    public final boolean attackerIsPlayer, targetIsPlayer;
    public final long timestamp;
    public AttackContext(String attackerId, String targetId, String worldId, String sourceId, AttackType type, boolean attackerIsPlayer, boolean targetIsPlayer, long timestamp) {
        this.attackerId=clean(attackerId);
        this.targetId=clean(targetId);
        this.worldId=clean(worldId);
        this.sourceId=clean(sourceId);
        this.type=type==null?AttackType.UNKNOWN:type;
        this.attackerIsPlayer=attackerIsPlayer;
        this.targetIsPlayer=targetIsPlayer;
        this.timestamp=timestamp;
    }
    private String clean(String s) {
        return s==null?"":s.trim();
    }
}
