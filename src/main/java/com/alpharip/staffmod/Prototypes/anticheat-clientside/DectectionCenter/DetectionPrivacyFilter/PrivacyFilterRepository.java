package com.alpharip.staffmod.detectioncenter.privacyfilter;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionPrivacyFilter records. */
public final class PrivacyFilterRepository {
 private final int capacity; private final LinkedHashMap<String,PrivacyFilterRecord> records=new LinkedHashMap<String,PrivacyFilterRecord>();
 public PrivacyFilterRepository(){this(2000);}
 public PrivacyFilterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(PrivacyFilterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized PrivacyFilterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<PrivacyFilterRecord> query(PrivacyFilterQuery query){
  PrivacyFilterQuery actual=query==null?PrivacyFilterQuery.all():query;List<PrivacyFilterRecord> result=new ArrayList<PrivacyFilterRecord>();
  for(PrivacyFilterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<PrivacyFilterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<PrivacyFilterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}