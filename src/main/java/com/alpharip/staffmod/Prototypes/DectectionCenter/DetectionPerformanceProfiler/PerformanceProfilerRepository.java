package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionPerformanceProfiler records. */
public final class PerformanceProfilerRepository {
 private final int capacity; private final LinkedHashMap<String,PerformanceProfilerRecord> records=new LinkedHashMap<String,PerformanceProfilerRecord>();
 public PerformanceProfilerRepository(){this(2000);}
 public PerformanceProfilerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(PerformanceProfilerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized PerformanceProfilerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<PerformanceProfilerRecord> query(PerformanceProfilerQuery query){
  PerformanceProfilerQuery actual=query==null?PerformanceProfilerQuery.all():query;List<PerformanceProfilerRecord> result=new ArrayList<PerformanceProfilerRecord>();
  for(PerformanceProfilerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<PerformanceProfilerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<PerformanceProfilerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}