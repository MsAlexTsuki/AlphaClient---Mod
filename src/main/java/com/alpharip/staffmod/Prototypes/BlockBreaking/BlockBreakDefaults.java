package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Supplies explicit block-break restriction templates for local configuration. */
public final class BlockBreakDefaults {
    private BlockBreakDefaults() {
    }

    public static BlockBreakRestriction denyAll() {
        return new BlockBreakRuleBuilder()
                .id("deny-all-block-breaking")
                .priority(1000)
                .reason("All block breaking is disabled.")
                .decision(BlockBreakDecision.BLOCK)
                .build();
    }

    public static BlockBreakRestriction denyBelowY(int y) {
        return new BlockBreakRuleBuilder()
                .id("deny-below-y-" + y)
                .priority(100)
                .reason("Block breaking below configured height is disabled.")
                .yRange(Integer.MIN_VALUE, y)
                .decision(BlockBreakDecision.BLOCK)
                .build();
    }
}
