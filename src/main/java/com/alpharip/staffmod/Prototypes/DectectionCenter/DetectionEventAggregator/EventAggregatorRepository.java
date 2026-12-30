package com.alpharip.staffmod.detectioncenter.eventaggregator;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEventAggregator records. */
public final class EventAggregatorRepository {
 private final int capacity; private final LinkedHashMap<String,EventAggregatorRecord> records=new LinkedHashMap<String,EventAggregatorRecord>();
 public EventAggregatorRepository(){this(2000);}
 public EventAggregatorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EventAggregatorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EventAggregatorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EventAggregatorRecord> query(EventAggregatorQuery query){
  EventAggregatorQuery actual=query==null?EventAggregatorQuery.all():query;List<EventAggregatorRecord> result=new ArrayList<EventAggregatorRecord>();
  for(EventAggregatorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EventAggregatorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EventAggregatorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}