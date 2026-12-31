package com.alpharip.staffmod.detectioncenter.ruleversioning;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleVersioning records. */
public final class RuleVersioningRepository {
 private final int capacity; private final LinkedHashMap<String,RuleVersioningRecord> records=new LinkedHashMap<String,RuleVersioningRecord>();
 public RuleVersioningRepository(){this(2000);}
 public RuleVersioningRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleVersioningRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleVersioningRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleVersioningRecord> query(RuleVersioningQuery query){
  RuleVersioningQuery actual=query==null?RuleVersioningQuery.all():query;List<RuleVersioningRecord> result=new ArrayList<RuleVersioningRecord>();
  for(RuleVersioningRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleVersioningRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleVersioningRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}