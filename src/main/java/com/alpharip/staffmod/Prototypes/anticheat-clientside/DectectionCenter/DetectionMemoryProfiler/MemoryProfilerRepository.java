package com.alpharip.staffmod.detectioncenter.memoryprofiler;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionMemoryProfiler records. */
public final class MemoryProfilerRepository {
 private final int capacity; private final LinkedHashMap<String,MemoryProfilerRecord> records=new LinkedHashMap<String,MemoryProfilerRecord>();
 public MemoryProfilerRepository(){this(2000);}
 public MemoryProfilerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(MemoryProfilerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized MemoryProfilerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<MemoryProfilerRecord> query(MemoryProfilerQuery query){
  MemoryProfilerQuery actual=query==null?MemoryProfilerQuery.all():query;List<MemoryProfilerRecord> result=new ArrayList<MemoryProfilerRecord>();
  for(MemoryProfilerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<MemoryProfilerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<MemoryProfilerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}