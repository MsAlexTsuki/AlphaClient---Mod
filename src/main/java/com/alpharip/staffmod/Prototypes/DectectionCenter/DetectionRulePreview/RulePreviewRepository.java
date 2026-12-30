package com.alpharip.staffmod.detectioncenter.rulepreview;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRulePreview records. */
public final class RulePreviewRepository {
 private final int capacity; private final LinkedHashMap<String,RulePreviewRecord> records=new LinkedHashMap<String,RulePreviewRecord>();
 public RulePreviewRepository(){this(2000);}
 public RulePreviewRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RulePreviewRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RulePreviewRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RulePreviewRecord> query(RulePreviewQuery query){
  RulePreviewQuery actual=query==null?RulePreviewQuery.all():query;List<RulePreviewRecord> result=new ArrayList<RulePreviewRecord>();
  for(RulePreviewRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RulePreviewRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RulePreviewRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}