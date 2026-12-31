package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Synchronized newest-first in-memory history with bounded retention. */
public final class InMemoryRhythmHistory implements RhythmHistory {
 private final int limit;private final List<RhythmHistoryEntry> entries=new ArrayList<RhythmHistoryEntry>();
 public InMemoryRhythmHistory(int limit){this.limit=Math.max(1,Math.min(10000,limit));}
 public synchronized void add(RhythmHistoryEntry e){if(e==null)return;entries.add(0,e);while(entries.size()>limit)entries.remove(entries.size()-1);}
 public synchronized List<RhythmHistoryEntry> listNewestFirst(){return Collections.unmodifiableList(new ArrayList<RhythmHistoryEntry>(entries));}public synchronized void clear(){entries.clear();}
}
