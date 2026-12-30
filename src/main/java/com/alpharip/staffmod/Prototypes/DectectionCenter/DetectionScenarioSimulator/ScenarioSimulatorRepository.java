package com.alpharip.staffmod.detectioncenter.scenariosimulator;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionScenarioSimulator records. */
public final class ScenarioSimulatorRepository {
 private final int capacity; private final LinkedHashMap<String,ScenarioSimulatorRecord> records=new LinkedHashMap<String,ScenarioSimulatorRecord>();
 public ScenarioSimulatorRepository(){this(2000);}
 public ScenarioSimulatorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ScenarioSimulatorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ScenarioSimulatorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ScenarioSimulatorRecord> query(ScenarioSimulatorQuery query){
  ScenarioSimulatorQuery actual=query==null?ScenarioSimulatorQuery.all():query;List<ScenarioSimulatorRecord> result=new ArrayList<ScenarioSimulatorRecord>();
  for(ScenarioSimulatorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ScenarioSimulatorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ScenarioSimulatorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}