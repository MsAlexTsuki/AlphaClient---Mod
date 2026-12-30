package com.alpharip.staffmod.detectioncenter.ruleimporter;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleImporter records. */
public final class RuleImporterRepository {
 private final int capacity; private final LinkedHashMap<String,RuleImporterRecord> records=new LinkedHashMap<String,RuleImporterRecord>();
 public RuleImporterRepository(){this(2000);}
 public RuleImporterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleImporterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleImporterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleImporterRecord> query(RuleImporterQuery query){
  RuleImporterQuery actual=query==null?RuleImporterQuery.all():query;List<RuleImporterRecord> result=new ArrayList<RuleImporterRecord>();
  for(RuleImporterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleImporterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleImporterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}