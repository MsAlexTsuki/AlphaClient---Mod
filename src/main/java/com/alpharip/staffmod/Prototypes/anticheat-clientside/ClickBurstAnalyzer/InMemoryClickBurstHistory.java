package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Newest-first, bounded process-local analysis history. */
public final class InMemoryClickBurstHistory implements ClickBurstHistory {
 private final int limit; private final List<ClickBurstHistoryEntry> entries=new ArrayList<ClickBurstHistoryEntry>();
 public InMemoryClickBurstHistory(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickBurstHistoryEntry e){if(e!=null){entries.add(0,e);while(entries.size()>limit)entries.remove(entries.size()-1);}}
 public synchronized List<ClickBurstHistoryEntry> list(){return Collections.unmodifiableList(new ArrayList<ClickBurstHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}
