package com.alpharip.staffmod.blockguide;

/** Validated display settings. The guide is enabled by default, matching the source idea. */
public final class BlockGuideSettings {
    private boolean enabled = true;
    private boolean showBlockName = true;
    private boolean showRegistryId = false;
    private boolean showHardness = true;
    private boolean showHarvestTool = true;
    private boolean showHarvestLevel = true;
    private boolean showHarvestability = true;
    private boolean showDrops = true;
    private int maxDrops = 5;
    private int xOffset = 8;
    private int yOffset = 8;

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean v) { enabled = v; }
    public synchronized boolean isShowBlockName() { return showBlockName; }
    public synchronized void setShowBlockName(boolean v) { showBlockName = v; }
    public synchronized boolean isShowRegistryId() { return showRegistryId; }
    public synchronized void setShowRegistryId(boolean v) { showRegistryId = v; }
    public synchronized boolean isShowHardness() { return showHardness; }
    public synchronized void setShowHardness(boolean v) { showHardness = v; }
    public synchronized boolean isShowHarvestTool() { return showHarvestTool; }
    public synchronized void setShowHarvestTool(boolean v) { showHarvestTool = v; }
    public synchronized boolean isShowHarvestLevel() { return showHarvestLevel; }
    public synchronized void setShowHarvestLevel(boolean v) { showHarvestLevel = v; }
    public synchronized boolean isShowHarvestability() { return showHarvestability; }
    public synchronized void setShowHarvestability(boolean v) { showHarvestability = v; }
    public synchronized boolean isShowDrops() { return showDrops; }
    public synchronized void setShowDrops(boolean v) { showDrops = v; }
    public synchronized int getMaxDrops() { return maxDrops; }
    public synchronized void setMaxDrops(int v) { maxDrops = Math.max(1, Math.min(12, v)); }
    public synchronized int getXOffset() { return xOffset; }
    public synchronized void setXOffset(int v) { xOffset = Math.max(0, Math.min(300, v)); }
    public synchronized int getYOffset() { return yOffset; }
    public synchronized void setYOffset(int v) { yOffset = Math.max(0, Math.min(300, v)); }
}
