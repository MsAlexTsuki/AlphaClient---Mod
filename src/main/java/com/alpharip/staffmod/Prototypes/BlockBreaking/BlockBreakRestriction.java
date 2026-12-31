package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakRestriction implements BlockBreakRule {
    private final String id, reason;
    private final int priority;
    private final boolean enabled, playersOnly;
    private final BlockBreakDecision decision;
    private final Set<String>players, blocks, tools, worlds, dimensions;
    private final Integer minY, maxY;
    public BlockBreakRestriction(String id, int priority, boolean enabled, String reason, BlockBreakDecision decision, Set<String>players, Set<String>blocks, Set<String>tools, Set<String>worlds, Set<String>dimensions, Integer minY, Integer maxY, boolean playersOnly) {
        this.id=id;
        this.priority=priority;
        this.enabled=enabled;
        this.reason=reason;
        this.decision=decision;
        this.players=copy(players);
        this.blocks=copy(blocks);
        this.tools=copy(tools);
        this.worlds=copy(worlds);
        this.dimensions=copy(dimensions);
        this.minY=minY;
        this.maxY=maxY;
        this.playersOnly=playersOnly;
    }
    private Set<String>copy(Set<String>s) {
        return s==null?Collections.<String>emptySet():Collections.unmodifiableSet(new HashSet<String>(s));
    }
    public String getId() {
        return id;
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
    public BlockBreakDecision getDecision() {
        return decision;
    }
    public boolean matches(BlockBreakContext c) {
        return c!=null&&(!playersOnly||c.playerActor)&&(players.isEmpty()||players.contains(c.playerId))&&(blocks.isEmpty()||blocks.contains(c.blockId))&&(tools.isEmpty()||tools.contains(c.toolId))&&(worlds.isEmpty()||worlds.contains(c.worldId))&&(dimensions.isEmpty()||dimensions.contains(c.dimensionId))&&(minY==null||c.y>=minY)&&(maxY==null||c.y<=maxY);
    }
}
