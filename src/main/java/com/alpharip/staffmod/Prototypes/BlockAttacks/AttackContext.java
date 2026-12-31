package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Immutable facts supplied for one attack decision. */
public final class AttackContext {
    public final String attackerId;
    public final String targetId;
    public final String worldId;
    public final String sourceId;
    public final AttackType type;
    public final boolean attackerIsPlayer;
    public final boolean targetIsPlayer;
    public final long timestamp;

    public AttackContext(
            String attackerId,
            String targetId,
            String worldId,
            String sourceId,
            AttackType type,
            boolean attackerIsPlayer,
            boolean targetIsPlayer,
            long timestamp) {
        this.attackerId = clean(attackerId);
        this.targetId = clean(targetId);
        this.worldId = clean(worldId);
        this.sourceId = clean(sourceId);
        this.type = type == null ? AttackType.UNKNOWN : type;
        this.attackerIsPlayer = attackerIsPlayer;
        this.targetIsPlayer = targetIsPlayer;
        this.timestamp = timestamp;
    }

    public boolean isValid() {
        return !attackerId.isEmpty() && !targetId.isEmpty() && timestamp >= 0L;
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
