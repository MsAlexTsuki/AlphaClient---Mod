package com.alpharip.staffmod.detectioncenter.benchmarksuite;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionBenchmarkSuite records. */
public final class BenchmarkSuiteRepository {
 private final int capacity; private final LinkedHashMap<String,BenchmarkSuiteRecord> records=new LinkedHashMap<String,BenchmarkSuiteRecord>();
 public BenchmarkSuiteRepository(){this(2000);}
 public BenchmarkSuiteRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(BenchmarkSuiteRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized BenchmarkSuiteRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<BenchmarkSuiteRecord> query(BenchmarkSuiteQuery query){
  BenchmarkSuiteQuery actual=query==null?BenchmarkSuiteQuery.all():query;List<BenchmarkSuiteRecord> result=new ArrayList<BenchmarkSuiteRecord>();
  for(BenchmarkSuiteRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<BenchmarkSuiteRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<BenchmarkSuiteRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}