package com.alpharip.staffmod.autowalk;

import java.util.*; public final class InMemoryAutoWalkRecordStore implements AutoWalkRecordStore {
 private final List<AutoWalkRecord> records=new ArrayList<AutoWalkRecord>(); private long sequence;
 public synchronized void add(String value){if(value!=null)records.add(new AutoWalkRecord(value,++sequence));}
 public synchronized List<AutoWalkRecord> list(){return Collections.unmodifiableList(new ArrayList<AutoWalkRecord>(records));}
 public synchronized List<AutoWalkRecord> search(String query){if(query==null||query.trim().isEmpty())return list();String q=query.toLowerCase(Locale.ROOT);List<AutoWalkRecord> out=new ArrayList<AutoWalkRecord>();for(AutoWalkRecord r:records)if(r.getValue().toLowerCase(Locale.ROOT).contains(q))out.add(r);return Collections.unmodifiableList(out);}
 public synchronized void clear(){records.clear();}
}
