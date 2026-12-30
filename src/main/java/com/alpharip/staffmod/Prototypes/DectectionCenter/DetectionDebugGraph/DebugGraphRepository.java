package com.alpharip.staffmod.detectioncenter.debuggraph;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionDebugGraph records. */
public final class DebugGraphRepository {
 private final int capacity; private final LinkedHashMap<String,DebugGraphRecord> records=new LinkedHashMap<String,DebugGraphRecord>();
 public DebugGraphRepository(){this(2000);}
 public DebugGraphRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(DebugGraphRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized DebugGraphRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<DebugGraphRecord> query(DebugGraphQuery query){
  DebugGraphQuery actual=query==null?DebugGraphQuery.all():query;List<DebugGraphRecord> result=new ArrayList<DebugGraphRecord>();
  for(DebugGraphRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<DebugGraphRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<DebugGraphRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}