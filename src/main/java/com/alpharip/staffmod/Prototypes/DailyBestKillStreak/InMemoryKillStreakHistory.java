package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Bounded, synchronized, newest-first in-memory history. */
public final class InMemoryKillStreakHistory implements KillStreakHistory {
 private final int limit;private long sequence;private final List<KillStreakHistoryEntry> entries=new ArrayList<KillStreakHistoryEntry>();
 public InMemoryKillStreakHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit");this.limit=limit;}
 public synchronized void add(KillStreakRecord r){if(r==null)return;entries.add(0,new KillStreakHistoryEntry(++sequence,r));while(entries.size()>limit)entries.remove(entries.size()-1);}
 public synchronized List<KillStreakHistoryEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<KillStreakHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}
