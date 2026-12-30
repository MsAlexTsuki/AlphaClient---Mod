package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionThresholdSimulator records. */
public final class ThresholdSimulatorRepository {
 private final int capacity; private final LinkedHashMap<String,ThresholdSimulatorRecord> records=new LinkedHashMap<String,ThresholdSimulatorRecord>();
 public ThresholdSimulatorRepository(){this(2000);}
 public ThresholdSimulatorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ThresholdSimulatorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ThresholdSimulatorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ThresholdSimulatorRecord> query(ThresholdSimulatorQuery query){
  ThresholdSimulatorQuery actual=query==null?ThresholdSimulatorQuery.all():query;List<ThresholdSimulatorRecord> result=new ArrayList<ThresholdSimulatorRecord>();
  for(ThresholdSimulatorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ThresholdSimulatorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ThresholdSimulatorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}