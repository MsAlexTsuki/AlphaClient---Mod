package com.alpharip.staffmod.detectioncenter.alertrouting;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertRouting records. */
public final class AlertRoutingRepository {
 private final int capacity; private final LinkedHashMap<String,AlertRoutingRecord> records=new LinkedHashMap<String,AlertRoutingRecord>();
 public AlertRoutingRepository(){this(2000);}
 public AlertRoutingRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertRoutingRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertRoutingRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertRoutingRecord> query(AlertRoutingQuery query){
  AlertRoutingQuery actual=query==null?AlertRoutingQuery.all():query;List<AlertRoutingRecord> result=new ArrayList<AlertRoutingRecord>();
  for(AlertRoutingRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertRoutingRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertRoutingRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}