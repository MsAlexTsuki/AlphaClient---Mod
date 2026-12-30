package com.alpharip.staffmod.detectioncenter.performancemonitor;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionPerformanceMonitor records. */
public final class PerformanceMonitorRepository {
 private final int capacity; private final LinkedHashMap<String,PerformanceMonitorRecord> records=new LinkedHashMap<String,PerformanceMonitorRecord>();
 public PerformanceMonitorRepository(){this(2000);}
 public PerformanceMonitorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(PerformanceMonitorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized PerformanceMonitorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<PerformanceMonitorRecord> query(PerformanceMonitorQuery query){
  PerformanceMonitorQuery actual=query==null?PerformanceMonitorQuery.all():query;List<PerformanceMonitorRecord> result=new ArrayList<PerformanceMonitorRecord>();
  for(PerformanceMonitorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<PerformanceMonitorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<PerformanceMonitorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}