package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterHistory {
    private final List<BlockCounterHistoryEntry>entries=new ArrayList<BlockCounterHistoryEntry>();
    public synchronized void add(BlockCounterHistoryEntry e, int limit) {
        if(e==null)return;
        entries.add(e);
        while(entries.size()>Math.max(1, limit))entries.remove(0);
    }
    public synchronized List<BlockCounterHistoryEntry>snapshot() {
        return Collections.unmodifiableList(new ArrayList<BlockCounterHistoryEntry>(entries));
    }
    public synchronized void clear() {
        entries.clear();
    }
}
