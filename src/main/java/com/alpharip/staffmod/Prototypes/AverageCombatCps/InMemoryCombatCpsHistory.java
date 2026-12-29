package com.alpharip.staffmod.averagecombatcps;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Synchronized bounded newest-first process-local result history. */
public final class InMemoryCombatCpsHistory implements CombatCpsHistory{
 private final List<CombatCpsHistoryEntry> entries=new ArrayList<CombatCpsHistoryEntry>();
 public synchronized void add(CombatCpsHistoryEntry e,int limit){if(e==null||limit<=0)return;entries.add(0,e);while(entries.size()>limit)entries.remove(entries.size()-1);}
 public synchronized List<CombatCpsHistoryEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<CombatCpsHistoryEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}