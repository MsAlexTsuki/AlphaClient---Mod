package com.alpharip.staffmod.detectioncenter.alertlevels;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionAlertLevels records. */
public final class AlertLevelsRepository {
 private final int capacity; private final LinkedHashMap<String,AlertLevelsRecord> records=new LinkedHashMap<String,AlertLevelsRecord>();
 public AlertLevelsRepository(){this(2000);}
 public AlertLevelsRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(AlertLevelsRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized AlertLevelsRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<AlertLevelsRecord> query(AlertLevelsQuery query){
  AlertLevelsQuery actual=query==null?AlertLevelsQuery.all():query;List<AlertLevelsRecord> result=new ArrayList<AlertLevelsRecord>();
  for(AlertLevelsRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<AlertLevelsRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AlertLevelsRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}