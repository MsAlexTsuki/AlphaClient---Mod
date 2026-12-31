package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterFilter {
    private final Set<String>included, excluded, categories;
    private final boolean blocksOnly, includeHotbar, includeMain, includeArmor, includeOffhand;
    public BlockCounterFilter(Set<String>in, Set<String>ex, Set<String>cat, boolean only, boolean hotbar, boolean main, boolean armor, boolean off) {
        included=cp(in);
        excluded=cp(ex);
        categories=cp(cat);
        blocksOnly=only;
        includeHotbar=hotbar;
        includeMain=main;
        includeArmor=armor;
        includeOffhand=off;
    }
    private static Set<String>cp(Set<String>s) {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(s==null?Collections.<String>emptySet():s));
    }
    public static BlockCounterFilter defaults() {
        return new BlockCounterFilter(null, null, null, true, true, true, false, false);
    }
    public boolean accepts(BlockCounterItem i) {
        if(i==null||blocksOnly&&!i.isBlock()||excluded.contains(i.getItemId()))return false;
        if(!included.isEmpty()&&!included.contains(i.getItemId()))return false;
        return categories.isEmpty()||categories.contains(i.getCategory());
    }
    public Set<String>getIncluded() {
        return included;
    }
    public Set<String>getExcluded() {
        return excluded;
    }
    public Set<String>getCategories() {
        return categories;
    }
    public boolean isBlocksOnly() {
        return blocksOnly;
    }
    public boolean includesHotbar() {
        return includeHotbar;
    }
    public boolean includesMain() {
        return includeMain;
    }
    public boolean includesArmor() {
        return includeArmor;
    }
    public boolean includesOffhand() {
        return includeOffhand;
    }
}
