package com.alpharip.staffmod.detectioncenter.ruleprofiles;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionRuleProfiles records. */
public final class RuleProfilesRepository {
 private final int capacity; private final LinkedHashMap<String,RuleProfilesRecord> records=new LinkedHashMap<String,RuleProfilesRecord>();
 public RuleProfilesRepository(){this(2000);}
 public RuleProfilesRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(RuleProfilesRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized RuleProfilesRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<RuleProfilesRecord> query(RuleProfilesQuery query){
  RuleProfilesQuery actual=query==null?RuleProfilesQuery.all():query;List<RuleProfilesRecord> result=new ArrayList<RuleProfilesRecord>();
  for(RuleProfilesRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<RuleProfilesRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<RuleProfilesRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}