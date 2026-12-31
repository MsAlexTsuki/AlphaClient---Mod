package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Immutable item/category and inventory-section filter. */
public final class BlockCounterFilter {
    private final Set<String> included;
    private final Set<String> excluded;
    private final Set<String> categories;
    private final boolean blocksOnly;
    private final boolean includeHotbar;
    private final boolean includeMain;
    private final boolean includeArmor;
    private final boolean includeOffhand;

    public BlockCounterFilter(
            Set<String> included,
            Set<String> excluded,
            Set<String> categories,
            boolean blocksOnly,
            boolean includeHotbar,
            boolean includeMain,
            boolean includeArmor,
            boolean includeOffhand) {
        this.included = copy(included);
        this.excluded = copy(excluded);
        this.categories = copy(categories);
        this.blocksOnly = blocksOnly;
        this.includeHotbar = includeHotbar;
        this.includeMain = includeMain;
        this.includeArmor = includeArmor;
        this.includeOffhand = includeOffhand;
    }

    public static BlockCounterFilter defaults() {
        return new BlockCounterFilter(null, null, null, true, true, true, false, false);
    }

    public boolean accepts(BlockCounterItem item) {
        if (item == null || (blocksOnly && !item.isBlock())
                || excluded.contains(item.getItemId())) {
            return false;
        }
        if (!included.isEmpty() && !included.contains(item.getItemId())) {
            return false;
        }
        if (!categories.isEmpty() && !categories.contains(item.getCategory())) {
            return false;
        }

        switch (item.getSection()) {
            case HOTBAR:
                return includeHotbar;
            case MAIN:
                return includeMain;
            case ARMOR:
                return includeArmor;
            case OFFHAND:
                return includeOffhand;
            case OTHER:
            default:
                return false;
        }
    }

    public Set<String> getIncluded() { return included; }
    public Set<String> getExcluded() { return excluded; }
    public Set<String> getCategories() { return categories; }
    public boolean isBlocksOnly() { return blocksOnly; }
    public boolean includesHotbar() { return includeHotbar; }
    public boolean includesMain() { return includeMain; }
    public boolean includesArmor() { return includeArmor; }
    public boolean includesOffhand() { return includeOffhand; }

    private static Set<String> copy(Set<String> values) {
        Set<String> result = new LinkedHashSet<String>();
        if (values != null) {
            for (String value : values) {
                if (value != null && !value.trim().isEmpty()) {
                    result.add(value.trim());
                }
            }
        }
        return Collections.unmodifiableSet(result);
    }
}
