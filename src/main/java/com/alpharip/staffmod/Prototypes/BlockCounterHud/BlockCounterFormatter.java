package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterFormatter {
    public List<BlockCounterLine>format(BlockCounterAggregate a, BlockCounterSettings s) {
        List<BlockCounterLine>v=new ArrayList<BlockCounterLine>();
        if(a==null||s==null)return v;
        switch(s.getMode()) {
            case TOTAL_ITEMS:v.add(new BlockCounterLine("total", "Blocks", a.getTotalItems()));
            break;
            case UNIQUE_TYPES:v.add(new BlockCounterLine("types", "Block types", a.getUniqueTypes()));
            break;
            case FULL_STACKS:v.add(new BlockCounterLine("stacks", "Full stacks", a.getFullStacks()));
            break;
            case CATEGORY_BREAKDOWN:for(Map.Entry<String, Integer>e:a.getByCategory().entrySet())v.add(new BlockCounterLine(e.getKey(), e.getKey(), e.getValue()));
            break;
            default:v.add(new BlockCounterLine("total", "Blocks", a.getTotalItems()));
            v.add(new BlockCounterLine("types", "Types", a.getUniqueTypes()));
        }
        return new BlockCounterSorter().sort(v, s.getSort());
    }
}
