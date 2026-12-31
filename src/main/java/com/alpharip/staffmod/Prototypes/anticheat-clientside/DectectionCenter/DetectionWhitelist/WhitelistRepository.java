package com.alpharip.staffmod.detectioncenter.whitelist;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionWhitelist records. */
public final class WhitelistRepository {
 private final int capacity; private final LinkedHashMap<String,WhitelistRecord> records=new LinkedHashMap<String,WhitelistRecord>();
 public WhitelistRepository(){this(2000);}
 public WhitelistRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(WhitelistRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized WhitelistRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<WhitelistRecord> query(WhitelistQuery query){
  WhitelistQuery actual=query==null?WhitelistQuery.all():query;List<WhitelistRecord> result=new ArrayList<WhitelistRecord>();
  for(WhitelistRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<WhitelistRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<WhitelistRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}