package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class InMemoryClickIntervalHistory implements ClickIntervalHistory {
 private final int limit;private final List<ClickIntervalHistoryEntry> entries=new ArrayList<ClickIntervalHistoryEntry>();
 public InMemoryClickIntervalHistory(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickIntervalAnalysis analysis){if(analysis==null)return;entries.add(0,new ClickIntervalHistoryEntry(analysis));while(entries.size()>limit)entries.remove(entries.size()-1);}
 public synchronized List<ClickIntervalHistoryEntry> listNewestFirst(){return Collections.unmodifiableList(new ArrayList<ClickIntervalHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}