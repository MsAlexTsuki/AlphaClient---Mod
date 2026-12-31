package com.alpharip.staffmod.detectioncenter.alertcomparison;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertComparison records. */
public final class AlertComparisonRepository {
 private final int capacity; private final LinkedHashMap<String,AlertComparisonRecord> records=new LinkedHashMap<String,AlertComparisonRecord>();
 public AlertComparisonRepository(){this(2000);}
 public AlertComparisonRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertComparisonRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertComparisonRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertComparisonRecord> query(AlertComparisonQuery query){
  AlertComparisonQuery actual=query==null?AlertComparisonQuery.all():query;List<AlertComparisonRecord> result=new ArrayList<AlertComparisonRecord>();
  for(AlertComparisonRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertComparisonRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertComparisonRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}