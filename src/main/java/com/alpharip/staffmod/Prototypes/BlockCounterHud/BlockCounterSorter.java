package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterSorter {
    public List<BlockCounterLine>sort(List<BlockCounterLine>input, final BlockCounterSortMode mode) {
        List<BlockCounterLine>v=new ArrayList<BlockCounterLine>(input==null?Collections.<BlockCounterLine>emptyList():input);
        Collections.sort(v, new Comparator<BlockCounterLine>() {
            public int compare(BlockCounterLine a, BlockCounterLine b) {
                if(mode==BlockCounterSortMode.COUNT_ASCENDING)return Integer.compare(a.getCount(), b.getCount());if(mode==BlockCounterSortMode.NAME_ASCENDING)return a.getLabel().compareToIgnoreCase(b.getLabel());if(mode==BlockCounterSortMode.CATEGORY_THEN_NAME) {
                    int c=a.getKey().compareToIgnoreCase(b.getKey());return c!=0?c:a.getLabel().compareToIgnoreCase(b.getLabel());
                }
                return Integer.compare(b.getCount(), a.getCount());
            }
        }
        );
        return Collections.unmodifiableList(v);
    }
}
