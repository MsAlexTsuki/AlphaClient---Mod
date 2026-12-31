package com.alpharip.staffmod.detectioncenter.alerthistory;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertHistory records. */
public final class AlertHistoryRepository {
 private final int capacity; private final LinkedHashMap<String,AlertHistoryRecord> records=new LinkedHashMap<String,AlertHistoryRecord>();
 public AlertHistoryRepository(){this(2000);}
 public AlertHistoryRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertHistoryRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertHistoryRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertHistoryRecord> query(AlertHistoryQuery query){
  AlertHistoryQuery actual=query==null?AlertHistoryQuery.all():query;List<AlertHistoryRecord> result=new ArrayList<AlertHistoryRecord>();
  for(AlertHistoryRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertHistoryRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertHistoryRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}