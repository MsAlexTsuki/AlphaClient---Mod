package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEventDeduplicator records. */
public final class EventDeduplicatorRepository {
 private final int capacity; private final LinkedHashMap<String,EventDeduplicatorRecord> records=new LinkedHashMap<String,EventDeduplicatorRecord>();
 public EventDeduplicatorRepository(){this(2000);}
 public EventDeduplicatorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EventDeduplicatorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EventDeduplicatorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EventDeduplicatorRecord> query(EventDeduplicatorQuery query){
  EventDeduplicatorQuery actual=query==null?EventDeduplicatorQuery.all():query;List<EventDeduplicatorRecord> result=new ArrayList<EventDeduplicatorRecord>();
  for(EventDeduplicatorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EventDeduplicatorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EventDeduplicatorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}