package com.alpharip.staffmod.detectioncenter.ruleeditor;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleEditor records. */
public final class RuleEditorRepository {
 private final int capacity; private final LinkedHashMap<String,RuleEditorRecord> records=new LinkedHashMap<String,RuleEditorRecord>();
 public RuleEditorRepository(){this(2000);}
 public RuleEditorRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleEditorRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleEditorRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleEditorRecord> query(RuleEditorQuery query){
  RuleEditorQuery actual=query==null?RuleEditorQuery.all():query;List<RuleEditorRecord> result=new ArrayList<RuleEditorRecord>();
  for(RuleEditorRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleEditorRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleEditorRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}