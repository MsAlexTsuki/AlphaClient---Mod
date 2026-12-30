package com.alpharip.staffmod.detectioncenter.replaysimulator;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionReplaySimulator records. */
public final class ReplaySimulatorRepository {
 private final int capacity; private final LinkedHashMap<String,ReplaySimulatorRecord> records=new LinkedHashMap<String,ReplaySimulatorRecord>();
 public ReplaySimulatorRepository(){this(2000);}
 public ReplaySimulatorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ReplaySimulatorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ReplaySimulatorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ReplaySimulatorRecord> query(ReplaySimulatorQuery query){
  ReplaySimulatorQuery actual=query==null?ReplaySimulatorQuery.all():query;List<ReplaySimulatorRecord> result=new ArrayList<ReplaySimulatorRecord>();
  for(ReplaySimulatorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ReplaySimulatorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ReplaySimulatorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}