package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable totals grouped by item ID and category. */
public final class BlockCounterAggregate {
    private final int totalItems;
    private final int uniqueTypes;
    private final int fullStacks;
    private final Map<String, Integer> byCategory;
    private final Map<String, Integer> byItem;

    public BlockCounterAggregate(
            int total,
            int types,
            int stacks,
            Map<String, Integer> categories,
            Map<String, Integer> items) {
        if (total < 0 || types < 0 || stacks < 0
                || categories == null || items == null) {
            throw new IllegalArgumentException("Aggregate counts and maps must be valid.");
        }
        this.totalItems = total;
        this.uniqueTypes = types;
        this.fullStacks = stacks;
        this.byCategory = Collections.unmodifiableMap(
                new LinkedHashMap<String, Integer>(categories));
        this.byItem = Collections.unmodifiableMap(
                new LinkedHashMap<String, Integer>(items));
    }

    public int getTotalItems() {
        return totalItems;
    }

    public int getUniqueTypes() {
        return uniqueTypes;
    }

    public int getFullStacks() {
        return fullStacks;
    }

    public Map<String, Integer> getByCategory() {
        return byCategory;
    }

    public Map<String, Integer> getByItem() {
        return byItem;
    }
}
