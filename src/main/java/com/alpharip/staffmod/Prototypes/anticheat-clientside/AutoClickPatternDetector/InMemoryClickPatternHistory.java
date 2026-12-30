package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Synchronized bounded newest-first process-local history. */
public final class InMemoryClickPatternHistory implements ClickPatternHistory{
 private final List<ClickPatternHistoryEntry> entries=new ArrayList<ClickPatternHistoryEntry>();
 public synchronized void add(ClickPatternHistoryEntry e,int limit){if(e==null||limit<=0)return;entries.add(0,e);while(entries.size()>limit)entries.remove(entries.size()-1);}
 public synchronized List<ClickPatternHistoryEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<ClickPatternHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}