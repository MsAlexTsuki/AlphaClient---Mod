package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterAggregator {
    public BlockCounterAggregate aggregate(BlockCounterInventorySnapshot snapshot, BlockCounterFilter filter) {
        int total=0, stacks=0;
        Map<String, Integer>items=new LinkedHashMap<String, Integer>(), cats=new LinkedHashMap<String, Integer>();
        if(snapshot!=null)for(BlockCounterItem i:snapshot.getItems())if(filter==null||filter.accepts(i)) {
            total+=i.getCount();
            stacks+=i.getFullStacks();
            items.put(i.getItemId(), (items.containsKey(i.getItemId())?items.get(i.getItemId()):0)+i.getCount());
            String c=i.getCategory().isEmpty()?"OTHER":i.getCategory();
            cats.put(c, (cats.containsKey(c)?cats.get(c):0)+i.getCount());
        }
        return new BlockCounterAggregate(total, items.size(), stacks, cats, items);
    }
}
