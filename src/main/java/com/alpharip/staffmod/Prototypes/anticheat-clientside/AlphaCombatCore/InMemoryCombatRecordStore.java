package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class InMemoryCombatRecordStore implements CombatRecordStore {
 private final int capacity; private final List<CombatRecord> records=new ArrayList<CombatRecord>(); public InMemoryCombatRecordStore(){this(5000);} public InMemoryCombatRecordStore(int c){if(c<1)throw new IllegalArgumentException("Capacity must be positive.");capacity=c;}
 public synchronized boolean add(CombatRecord r){if(r==null)return false;if(records.size()>=capacity)records.remove(0);records.add(r);return true;} public synchronized List<CombatRecord> list(){return Collections.unmodifiableList(new ArrayList<CombatRecord>(records));} public synchronized void clear(){records.clear();} public synchronized int size(){return records.size();}
}
