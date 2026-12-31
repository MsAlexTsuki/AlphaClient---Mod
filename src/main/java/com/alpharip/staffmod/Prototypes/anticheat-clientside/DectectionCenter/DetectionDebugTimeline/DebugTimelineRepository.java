package com.alpharip.staffmod.detectioncenter.debugtimeline;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionDebugTimeline records. */
public final class DebugTimelineRepository {
 private final int capacity; private final LinkedHashMap<String,DebugTimelineRecord> records=new LinkedHashMap<String,DebugTimelineRecord>();
 public DebugTimelineRepository(){this(2000);}
 public DebugTimelineRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(DebugTimelineRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized DebugTimelineRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<DebugTimelineRecord> query(DebugTimelineQuery query){
  DebugTimelineQuery actual=query==null?DebugTimelineQuery.all():query;List<DebugTimelineRecord> result=new ArrayList<DebugTimelineRecord>();
  for(DebugTimelineRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<DebugTimelineRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<DebugTimelineRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}