package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakRuleBuilder {
    private String id="", reason="Blocked by block-breaking restriction";
    private int priority;
    private boolean enabled=true, playersOnly;
    private BlockBreakDecision decision=BlockBreakDecision.BLOCK;
    private Set<String>players=new HashSet<String>(), blocks=new HashSet<String>(), tools=new HashSet<String>(), worlds=new HashSet<String>(), dimensions=new HashSet<String>();
    private Integer minY, maxY;
    public BlockBreakRuleBuilder id(String v) {
        id=v;
        return this;
    }
    public BlockBreakRuleBuilder priority(int v) {
        priority=v;
        return this;
    }
    public BlockBreakRuleBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public BlockBreakRuleBuilder reason(String v) {
        reason=v;
        return this;
    }
    public BlockBreakRuleBuilder decision(BlockBreakDecision v) {
        decision=v;
        return this;
    }
    public BlockBreakRuleBuilder player(String v) {
        players.add(v);
        return this;
    }
    public BlockBreakRuleBuilder block(String v) {
        blocks.add(v);
        return this;
    }
    public BlockBreakRuleBuilder tool(String v) {
        tools.add(v);
        return this;
    }
    public BlockBreakRuleBuilder world(String v) {
        worlds.add(v);
        return this;
    }
    public BlockBreakRuleBuilder dimension(String v) {
        dimensions.add(v);
        return this;
    }
    public BlockBreakRuleBuilder yRange(int min, int max) {
        minY=min;
        maxY=max;
        return this;
    }
    public BlockBreakRuleBuilder playersOnly() {
        playersOnly=true;
        return this;
    }
    public BlockBreakRestriction build() {
        return new BlockBreakRestriction(id, priority, enabled, reason, decision, players, blocks, tools, worlds, dimensions, minY, maxY, playersOnly);
    }
}
