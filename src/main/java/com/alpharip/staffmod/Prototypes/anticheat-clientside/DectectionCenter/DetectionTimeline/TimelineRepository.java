package com.alpharip.staffmod.detectioncenter.timeline;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionTimeline records. */
public final class TimelineRepository {
 private final int capacity; private final LinkedHashMap<String,TimelineRecord> records=new LinkedHashMap<String,TimelineRecord>();
 public TimelineRepository(){this(2000);}
 public TimelineRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(TimelineRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized TimelineRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<TimelineRecord> query(TimelineQuery query){
  TimelineQuery actual=query==null?TimelineQuery.all():query;List<TimelineRecord> result=new ArrayList<TimelineRecord>();
  for(TimelineRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<TimelineRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<TimelineRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}