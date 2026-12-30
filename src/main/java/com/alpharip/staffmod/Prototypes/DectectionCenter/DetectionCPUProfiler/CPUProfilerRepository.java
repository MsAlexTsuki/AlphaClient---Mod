package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionCPUProfiler records. */
public final class CPUProfilerRepository {
 private final int capacity; private final LinkedHashMap<String,CPUProfilerRecord> records=new LinkedHashMap<String,CPUProfilerRecord>();
 public CPUProfilerRepository(){this(2000);}
 public CPUProfilerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(CPUProfilerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized CPUProfilerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<CPUProfilerRecord> query(CPUProfilerQuery query){
  CPUProfilerQuery actual=query==null?CPUProfilerQuery.all():query;List<CPUProfilerRecord> result=new ArrayList<CPUProfilerRecord>();
  for(CPUProfilerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<CPUProfilerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<CPUProfilerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}