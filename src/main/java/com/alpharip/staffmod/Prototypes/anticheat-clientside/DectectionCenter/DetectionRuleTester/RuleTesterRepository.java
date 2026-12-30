package com.alpharip.staffmod.detectioncenter.ruletester;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleTester records. */
public final class RuleTesterRepository {
 private final int capacity; private final LinkedHashMap<String,RuleTesterRecord> records=new LinkedHashMap<String,RuleTesterRecord>();
 public RuleTesterRepository(){this(2000);}
 public RuleTesterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleTesterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleTesterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleTesterRecord> query(RuleTesterQuery query){
  RuleTesterQuery actual=query==null?RuleTesterQuery.all():query;List<RuleTesterRecord> result=new ArrayList<RuleTesterRecord>();
  for(RuleTesterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleTesterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleTesterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}