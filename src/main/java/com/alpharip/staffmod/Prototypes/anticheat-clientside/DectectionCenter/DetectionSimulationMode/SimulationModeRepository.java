package com.alpharip.staffmod.detectioncenter.simulationmode;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionSimulationMode records. */
public final class SimulationModeRepository {
 private final int capacity; private final LinkedHashMap<String,SimulationModeRecord> records=new LinkedHashMap<String,SimulationModeRecord>();
 public SimulationModeRepository(){this(2000);}
 public SimulationModeRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(SimulationModeRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized SimulationModeRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<SimulationModeRecord> query(SimulationModeQuery query){
  SimulationModeQuery actual=query==null?SimulationModeQuery.all():query;List<SimulationModeRecord> result=new ArrayList<SimulationModeRecord>();
  for(SimulationModeRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<SimulationModeRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<SimulationModeRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}