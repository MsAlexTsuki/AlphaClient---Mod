package com.alpharip.staffmod.detectioncenter.replaylinker;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionReplayLinker records. */
public final class ReplayLinkerRepository {
 private final int capacity; private final LinkedHashMap<String,ReplayLinkerRecord> records=new LinkedHashMap<String,ReplayLinkerRecord>();
 public ReplayLinkerRepository(){this(2000);}
 public ReplayLinkerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ReplayLinkerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ReplayLinkerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ReplayLinkerRecord> query(ReplayLinkerQuery query){
  ReplayLinkerQuery actual=query==null?ReplayLinkerQuery.all():query;List<ReplayLinkerRecord> result=new ArrayList<ReplayLinkerRecord>();
  for(ReplayLinkerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ReplayLinkerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ReplayLinkerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}