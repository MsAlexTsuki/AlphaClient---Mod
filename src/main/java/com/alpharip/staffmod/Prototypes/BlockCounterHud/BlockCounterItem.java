package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterItem {
    private final String itemId, displayName, category;
    private final int count, maxStackSize;
    private final boolean block;
    public BlockCounterItem(String id, String name, String category, int count, int max, boolean block) {
        itemId=c(id);
        displayName=c(name);
        this.category=c(category);
        this.count=Math.max(0, count);
        maxStackSize=Math.max(1, max);
        this.block=block;
    }
    private static String c(String s) {
        return s==null?"":s.trim();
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
    public int getFullStacks() {
        return count/maxStackSize;
    }
    public int getRemainder() {
        return count%maxStackSize;
    }
}
