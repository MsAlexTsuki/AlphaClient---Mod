package com.alpharip.staffmod.detectioncenter.alertescalation;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertEscalation records. */
public final class AlertEscalationRepository {
 private final int capacity; private final LinkedHashMap<String,AlertEscalationRecord> records=new LinkedHashMap<String,AlertEscalationRecord>();
 public AlertEscalationRepository(){this(2000);}
 public AlertEscalationRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertEscalationRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertEscalationRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertEscalationRecord> query(AlertEscalationQuery query){
  AlertEscalationQuery actual=query==null?AlertEscalationQuery.all():query;List<AlertEscalationRecord> result=new ArrayList<AlertEscalationRecord>();
  for(AlertEscalationRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertEscalationRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertEscalationRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}