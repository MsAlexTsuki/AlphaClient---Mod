package com.alpharip.staffmod.detectioncenter.alertcenter;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertCenter records. */
public final class AlertCenterRepository {
 private final int capacity; private final LinkedHashMap<String,AlertCenterRecord> records=new LinkedHashMap<String,AlertCenterRecord>();
 public AlertCenterRepository(){this(2000);}
 public AlertCenterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertCenterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertCenterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertCenterRecord> query(AlertCenterQuery query){
  AlertCenterQuery actual=query==null?AlertCenterQuery.all():query;List<AlertCenterRecord> result=new ArrayList<AlertCenterRecord>();
  for(AlertCenterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertCenterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertCenterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}