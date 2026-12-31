package com.alpharip.staffmod.Prototypes.SearchableItems;

import net.minecraft.item.ItemStack;

/** A searchable item variant and the metadata used by SI's filter system. */
public final class SIItemEntry {
    private final ItemStack stack;
    private final String id;
    private final String name;
    private final String category;
    private final String modId;
    private final String modName;
    private final String tooltipSearch;
    private final String oreDictionarySearch;
    private final String creativeTabsSearch;

    public SIItemEntry(ItemStack stack, String id, String name, String category,
                       String modId, String modName, String tooltipSearch,
                       String oreDictionarySearch, String creativeTabsSearch) {
        this.stack = stack == null ? null : stack.copy();
        this.id = safe(id);
        this.name = safe(name);
        this.category = category == null || category.isEmpty() ? "Other" : category;
        this.modId = safe(modId);
        this.modName = safe(modName);
        this.tooltipSearch = safe(tooltipSearch);
        this.oreDictionarySearch = safe(oreDictionarySearch);
        this.creativeTabsSearch = safe(creativeTabsSearch);
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }

    public ItemStack getStack() { return stack == null ? null : stack.copy(); }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getModId() { return modId; }
    public String getModName() { return modName; }
    public String getTooltipSearch() { return tooltipSearch; }
    public String getOreDictionarySearch() { return oreDictionarySearch; }
    public String getCreativeTabsSearch() { return creativeTabsSearch; }
}
