package com.alpharip.staffmod.detectioncenter.blacklist;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionBlacklist records. */
public final class BlacklistRepository {
 private final int capacity; private final LinkedHashMap<String,BlacklistRecord> records=new LinkedHashMap<String,BlacklistRecord>();
 public BlacklistRepository(){this(2000);}
 public BlacklistRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(BlacklistRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized BlacklistRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<BlacklistRecord> query(BlacklistQuery query){
  BlacklistQuery actual=query==null?BlacklistQuery.all():query;List<BlacklistRecord> result=new ArrayList<BlacklistRecord>();
  for(BlacklistRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<BlacklistRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<BlacklistRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}