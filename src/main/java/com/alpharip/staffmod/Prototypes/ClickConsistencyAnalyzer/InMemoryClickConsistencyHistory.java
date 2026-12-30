package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Newest-first, bounded process-local analysis history. */
public final class InMemoryClickConsistencyHistory implements ClickConsistencyHistory {
 private final int limit;private final List<ClickConsistencyHistoryEntry>entries=new ArrayList<ClickConsistencyHistoryEntry>();
 public InMemoryClickConsistencyHistory(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickConsistencyHistoryEntry e){if(e!=null){entries.add(0,e);while(entries.size()>limit)entries.remove(entries.size()-1);}}
 public synchronized List<ClickConsistencyHistoryEntry>list(){return Collections.unmodifiableList(new ArrayList<ClickConsistencyHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}
