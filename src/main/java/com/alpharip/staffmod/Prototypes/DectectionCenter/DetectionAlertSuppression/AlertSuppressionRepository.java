package com.alpharip.staffmod.detectioncenter.alertsuppression;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertSuppression records. */
public final class AlertSuppressionRepository {
 private final int capacity; private final LinkedHashMap<String,AlertSuppressionRecord> records=new LinkedHashMap<String,AlertSuppressionRecord>();
 public AlertSuppressionRepository(){this(2000);}
 public AlertSuppressionRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertSuppressionRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertSuppressionRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertSuppressionRecord> query(AlertSuppressionQuery query){
  AlertSuppressionQuery actual=query==null?AlertSuppressionQuery.all():query;List<AlertSuppressionRecord> result=new ArrayList<AlertSuppressionRecord>();
  for(AlertSuppressionRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertSuppressionRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertSuppressionRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}