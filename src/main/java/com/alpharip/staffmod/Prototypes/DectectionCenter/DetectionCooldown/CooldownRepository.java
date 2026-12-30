package com.alpharip.staffmod.detectioncenter.cooldown;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionCooldown records. */
public final class CooldownRepository {
 private final int capacity; private final LinkedHashMap<String,CooldownRecord> records=new LinkedHashMap<String,CooldownRecord>();
 public CooldownRepository(){this(2000);}
 public CooldownRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(CooldownRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized CooldownRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<CooldownRecord> query(CooldownQuery query){
  CooldownQuery actual=query==null?CooldownQuery.all():query;List<CooldownRecord> result=new ArrayList<CooldownRecord>();
  for(CooldownRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<CooldownRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<CooldownRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}