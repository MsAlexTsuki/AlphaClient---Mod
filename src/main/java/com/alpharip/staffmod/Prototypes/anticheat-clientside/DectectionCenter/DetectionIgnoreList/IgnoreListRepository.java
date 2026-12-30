package com.alpharip.staffmod.detectioncenter.ignorelist;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionIgnoreList records. */
public final class IgnoreListRepository {
 private final int capacity; private final LinkedHashMap<String,IgnoreListRecord> records=new LinkedHashMap<String,IgnoreListRecord>();
 public IgnoreListRepository(){this(2000);}
 public IgnoreListRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(IgnoreListRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized IgnoreListRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<IgnoreListRecord> query(IgnoreListQuery query){
  IgnoreListQuery actual=query==null?IgnoreListQuery.all():query;List<IgnoreListRecord> result=new ArrayList<IgnoreListRecord>();
  for(IgnoreListRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<IgnoreListRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<IgnoreListRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}