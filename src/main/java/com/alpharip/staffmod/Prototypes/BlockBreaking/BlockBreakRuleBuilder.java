package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.HashSet;
import java.util.Set;

/** Fluent builder for immutable block-break restrictions. */
public final class BlockBreakRuleBuilder {
    private String id = "";
    private String reason = "Blocked by block-breaking restriction";
    private int priority;
    private boolean enabled = true;
    private boolean playersOnly;
    private BlockBreakDecision decision = BlockBreakDecision.BLOCK;
    private final Set<String> players = new HashSet<String>();
    private final Set<String> blocks = new HashSet<String>();
    private final Set<String> tools = new HashSet<String>();
    private final Set<String> worlds = new HashSet<String>();
    private final Set<String> dimensions = new HashSet<String>();
    private Integer minY;
    private Integer maxY;

    public BlockBreakRuleBuilder id(String value) {
        id = value;
        return this;
    }

    public BlockBreakRuleBuilder priority(int value) {
        priority = value;
        return this;
    }

    public BlockBreakRuleBuilder enabled(boolean value) {
        enabled = value;
        return this;
    }

    public BlockBreakRuleBuilder reason(String value) {
        reason = value;
        return this;
    }

    public BlockBreakRuleBuilder decision(BlockBreakDecision value) {
        decision = value;
        return this;
    }

    public BlockBreakRuleBuilder player(String value) {
        if (value != null && !value.trim().isEmpty()) {
            players.add(value.trim());
        }
        return this;
    }

    public BlockBreakRuleBuilder block(String value) {
        if (value != null && !value.trim().isEmpty()) {
            blocks.add(value.trim());
        }
        return this;
    }

    public BlockBreakRuleBuilder tool(String value) {
        if (value != null && !value.trim().isEmpty()) {
            tools.add(value.trim());
        }
        return this;
    }

    public BlockBreakRuleBuilder world(String value) {
        if (value != null && !value.trim().isEmpty()) {
            worlds.add(value.trim());
        }
        return this;
    }

    public BlockBreakRuleBuilder dimension(String value) {
        if (value != null && !value.trim().isEmpty()) {
            dimensions.add(value.trim());
        }
        return this;
    }

    public BlockBreakRuleBuilder yRange(int minimum, int maximum) {
        minY = Integer.valueOf(minimum);
        maxY = Integer.valueOf(maximum);
        return this;
    }

    public BlockBreakRuleBuilder playersOnly() {
        playersOnly = true;
        return this;
    }

    public BlockBreakRestriction build() {
        return new BlockBreakRestriction(
                id,
                priority,
                enabled,
                reason,
                decision,
                players,
                blocks,
                tools,
                worlds,
                dimensions,
                minY,
                maxY,
                playersOnly);
    }
}
