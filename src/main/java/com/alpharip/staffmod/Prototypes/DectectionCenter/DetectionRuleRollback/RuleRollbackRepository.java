package com.alpharip.staffmod.detectioncenter.rulerollback;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleRollback records. */
public final class RuleRollbackRepository {
 private final int capacity; private final LinkedHashMap<String,RuleRollbackRecord> records=new LinkedHashMap<String,RuleRollbackRecord>();
 public RuleRollbackRepository(){this(2000);}
 public RuleRollbackRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleRollbackRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleRollbackRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleRollbackRecord> query(RuleRollbackQuery query){
  RuleRollbackQuery actual=query==null?RuleRollbackQuery.all():query;List<RuleRollbackRecord> result=new ArrayList<RuleRollbackRecord>();
  for(RuleRollbackRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleRollbackRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleRollbackRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}