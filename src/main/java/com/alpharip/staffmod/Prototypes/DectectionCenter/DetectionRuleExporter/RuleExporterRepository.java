package com.alpharip.staffmod.detectioncenter.ruleexporter;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleExporter records. */
public final class RuleExporterRepository {
 private final int capacity; private final LinkedHashMap<String,RuleExporterRecord> records=new LinkedHashMap<String,RuleExporterRecord>();
 public RuleExporterRepository(){this(2000);}
 public RuleExporterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleExporterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleExporterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleExporterRecord> query(RuleExporterQuery query){
  RuleExporterQuery actual=query==null?RuleExporterQuery.all():query;List<RuleExporterRecord> result=new ArrayList<RuleExporterRecord>();
  for(RuleExporterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleExporterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleExporterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}