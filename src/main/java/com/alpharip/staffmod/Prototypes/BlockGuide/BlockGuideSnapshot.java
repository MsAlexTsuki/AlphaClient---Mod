package com.alpharip.staffmod.blockguide;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.BlockPos;

/** Immutable data collected for the block currently targeted by the crosshair. */
public final class BlockGuideSnapshot {
    private final String displayName, registryId, harvestTool;
    private final float hardness;
    private final int harvestLevel;
    private final boolean harvestable;
    private final BlockPos position;
    private final List<BlockGuideDrop> drops;

    public BlockGuideSnapshot(String displayName, String registryId, float hardness,
            String harvestTool, int harvestLevel, boolean harvestable,
            BlockPos position, List<BlockGuideDrop> drops) {
        this.displayName = safe(displayName, "Unknown block");
        this.registryId = safe(registryId, "unknown");
        this.hardness = hardness;
        this.harvestTool = safe(harvestTool, "None");
        this.harvestLevel = harvestLevel;
        this.harvestable = harvestable;
        this.position = position == null ? null : new BlockPos(position);
        this.drops = Collections.unmodifiableList(new ArrayList<BlockGuideDrop>(drops));
    }
    private static String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
    public String getDisplayName() { return displayName; }
    public String getRegistryId() { return registryId; }
    public float getHardness() { return hardness; }
    public String getHarvestTool() { return harvestTool; }
    public int getHarvestLevel() { return harvestLevel; }
    public boolean canHarvest() { return harvestable; }
    public BlockPos getPosition() { return position == null ? null : new BlockPos(position); }
    public List<BlockGuideDrop> getDrops() { return drops; }
}
