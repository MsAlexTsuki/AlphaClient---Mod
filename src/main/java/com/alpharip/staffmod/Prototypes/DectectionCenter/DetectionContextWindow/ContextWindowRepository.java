package com.alpharip.staffmod.detectioncenter.contextwindow;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionContextWindow records. */
public final class ContextWindowRepository {
 private final int capacity; private final LinkedHashMap<String,ContextWindowRecord> records=new LinkedHashMap<String,ContextWindowRecord>();
 public ContextWindowRepository(){this(2000);}
 public ContextWindowRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ContextWindowRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ContextWindowRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ContextWindowRecord> query(ContextWindowQuery query){
  ContextWindowQuery actual=query==null?ContextWindowQuery.all():query;List<ContextWindowRecord> result=new ArrayList<ContextWindowRecord>();
  for(ContextWindowRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ContextWindowRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ContextWindowRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}