package com.alpharip.staffmod.detectioncenter.eventcapture;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEventCapture records. */
public final class EventCaptureRepository {
 private final int capacity; private final LinkedHashMap<String,EventCaptureRecord> records=new LinkedHashMap<String,EventCaptureRecord>();
 public EventCaptureRepository(){this(2000);}
 public EventCaptureRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EventCaptureRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EventCaptureRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EventCaptureRecord> query(EventCaptureQuery query){
  EventCaptureQuery actual=query==null?EventCaptureQuery.all():query;List<EventCaptureRecord> result=new ArrayList<EventCaptureRecord>();
  for(EventCaptureRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EventCaptureRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EventCaptureRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}