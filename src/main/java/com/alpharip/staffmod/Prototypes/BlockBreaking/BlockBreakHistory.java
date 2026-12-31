package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakHistory {
    private final List<BlockBreakRecord>records=new ArrayList<BlockBreakRecord>();
    public synchronized void add(BlockBreakRecord r, int max) {
        records.add(r);
        while(records.size()>max)records.remove(0);
    }
    public synchronized List<BlockBreakRecord>list() {
        return Collections.unmodifiableList(new ArrayList<BlockBreakRecord>(records));
    }
    public synchronized void clear() {
        records.clear();
    }
}
