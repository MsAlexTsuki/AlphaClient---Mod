package com.alpharip.staffmod.detectioncenter.eventprofiler;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEventProfiler records. */
public final class EventProfilerRepository {
 private final int capacity; private final LinkedHashMap<String,EventProfilerRecord> records=new LinkedHashMap<String,EventProfilerRecord>();
 public EventProfilerRepository(){this(2000);}
 public EventProfilerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EventProfilerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EventProfilerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EventProfilerRecord> query(EventProfilerQuery query){
  EventProfilerQuery actual=query==null?EventProfilerQuery.all():query;List<EventProfilerRecord> result=new ArrayList<EventProfilerRecord>();
  for(EventProfilerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EventProfilerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EventProfilerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}