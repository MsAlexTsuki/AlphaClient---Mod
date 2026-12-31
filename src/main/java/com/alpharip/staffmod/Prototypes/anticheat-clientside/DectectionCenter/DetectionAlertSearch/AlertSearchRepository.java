package com.alpharip.staffmod.detectioncenter.alertsearch;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertSearch records. */
public final class AlertSearchRepository {
 private final int capacity; private final LinkedHashMap<String,AlertSearchRecord> records=new LinkedHashMap<String,AlertSearchRecord>();
 public AlertSearchRepository(){this(2000);}
 public AlertSearchRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertSearchRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertSearchRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertSearchRecord> query(AlertSearchQuery query){
  AlertSearchQuery actual=query==null?AlertSearchQuery.all():query;List<AlertSearchRecord> result=new ArrayList<AlertSearchRecord>();
  for(AlertSearchRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertSearchRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertSearchRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}