package com.alpharip.staffmod.detectioncenter.debugoverlay;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionDebugOverlay records. */
public final class DebugOverlayRepository {
 private final int capacity; private final LinkedHashMap<String,DebugOverlayRecord> records=new LinkedHashMap<String,DebugOverlayRecord>();
 public DebugOverlayRepository(){this(2000);}
 public DebugOverlayRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(DebugOverlayRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized DebugOverlayRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<DebugOverlayRecord> query(DebugOverlayQuery query){
  DebugOverlayQuery actual=query==null?DebugOverlayQuery.all():query;List<DebugOverlayRecord> result=new ArrayList<DebugOverlayRecord>();
  for(DebugOverlayRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<DebugOverlayRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<DebugOverlayRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}