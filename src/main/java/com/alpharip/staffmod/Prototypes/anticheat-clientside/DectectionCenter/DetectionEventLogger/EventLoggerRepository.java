package com.alpharip.staffmod.detectioncenter.eventlogger;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEventLogger records. */
public final class EventLoggerRepository {
 private final int capacity; private final LinkedHashMap<String,EventLoggerRecord> records=new LinkedHashMap<String,EventLoggerRecord>();
 public EventLoggerRepository(){this(2000);}
 public EventLoggerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EventLoggerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EventLoggerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EventLoggerRecord> query(EventLoggerQuery query){
  EventLoggerQuery actual=query==null?EventLoggerQuery.all():query;List<EventLoggerRecord> result=new ArrayList<EventLoggerRecord>();
  for(EventLoggerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EventLoggerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EventLoggerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}