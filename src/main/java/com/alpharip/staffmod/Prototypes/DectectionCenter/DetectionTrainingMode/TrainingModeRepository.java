package com.alpharip.staffmod.detectioncenter.trainingmode;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionTrainingMode records. */
public final class TrainingModeRepository {
 private final int capacity; private final LinkedHashMap<String,TrainingModeRecord> records=new LinkedHashMap<String,TrainingModeRecord>();
 public TrainingModeRepository(){this(2000);}
 public TrainingModeRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(TrainingModeRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized TrainingModeRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<TrainingModeRecord> query(TrainingModeQuery query){
  TrainingModeQuery actual=query==null?TrainingModeQuery.all():query;List<TrainingModeRecord> result=new ArrayList<TrainingModeRecord>();
  for(TrainingModeRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<TrainingModeRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<TrainingModeRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}