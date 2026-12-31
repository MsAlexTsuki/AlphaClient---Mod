package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable item-stack aggregate captured from one inventory section. */
public final class BlockCounterItem {
    private final String itemId;
    private final String displayName;
    private final String category;
    private final int count;
    private final int maxStackSize;
    private final boolean block;
    private final BlockCounterInventorySection section;

    /** Backward-compatible constructor; legacy callers are treated as MAIN inventory entries. */
    public BlockCounterItem(
            String id, String name, String category, int count, int maxStackSize, boolean block) {
        this(id, name, category, count, maxStackSize, block,
                BlockCounterInventorySection.MAIN);
    }

    public BlockCounterItem(
            String id,
            String name,
            String category,
            int count,
            int maxStackSize,
            boolean block,
            BlockCounterInventorySection section) {
        itemId = clean(id);
        displayName = clean(name);
        this.category = clean(category);
        this.count = Math.max(0, count);
        this.maxStackSize = Math.max(1, maxStackSize);
        this.block = block;
        this.section = section == null ? BlockCounterInventorySection.OTHER : section;
    }

    public String getItemId() {
        return itemId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCategory() {
        return category;
    }

    public int getCount() {
        return count;
    }

    public int getMaxStackSize() {
        return maxStackSize;
    }

    public boolean isBlock() {
        return block;
    }

    public BlockCounterInventorySection getSection() {
        return section;
    }

    public int getFullStacks() {
        return count / maxStackSize;
    }

    public int getRemainder() {
        return count % maxStackSize;
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
