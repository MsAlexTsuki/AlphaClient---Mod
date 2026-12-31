package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterAggregate {
    private final int totalItems, uniqueTypes, fullStacks;
    private final Map<String, Integer>byCategory, byItem;
    public BlockCounterAggregate(int total, int types, int stacks, Map<String, Integer>cat, Map<String, Integer>items) {
        totalItems=total;
        uniqueTypes=types;
        fullStacks=stacks;
        byCategory=Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(cat));
        byItem=Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(items));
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
    public Map<String, Integer>getByCategory() {
        return byCategory;
    }
    public Map<String, Integer>getByItem() {
        return byItem;
    }
}
