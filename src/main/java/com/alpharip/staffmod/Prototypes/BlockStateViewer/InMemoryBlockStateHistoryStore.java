package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, synchronized history implementation for prototype use. */
public final class InMemoryBlockStateHistoryStore implements BlockStateHistoryStore {
    private final int capacity;
    private final List<BlockStateHistoryEntry> entries=new ArrayList<BlockStateHistoryEntry>();
    public InMemoryBlockStateHistoryStore(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
    public synchronized void add(BlockStateHistoryEntry entry){if(entry==null)throw new IllegalArgumentException("entry is required");entries.add(0,entry);while(entries.size()>capacity)entries.remove(entries.size()-1);}
    public synchronized List<BlockStateHistoryEntry> getRecent(int limit){int count=Math.max(0,Math.min(limit,entries.size()));return Collections.unmodifiableList(new ArrayList<BlockStateHistoryEntry>(entries.subList(0,count)));}
    public synchronized void clear(){entries.clear();}
}
