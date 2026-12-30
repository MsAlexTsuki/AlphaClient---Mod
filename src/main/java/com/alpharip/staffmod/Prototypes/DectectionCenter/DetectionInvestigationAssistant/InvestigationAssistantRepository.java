package com.alpharip.staffmod.detectioncenter.investigationassistant;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionInvestigationAssistant records. */
public final class InvestigationAssistantRepository {
 private final int capacity; private final LinkedHashMap<String,InvestigationAssistantRecord> records=new LinkedHashMap<String,InvestigationAssistantRecord>();
 public InvestigationAssistantRepository(){this(2000);}
 public InvestigationAssistantRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(InvestigationAssistantRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized InvestigationAssistantRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<InvestigationAssistantRecord> query(InvestigationAssistantQuery query){
  InvestigationAssistantQuery actual=query==null?InvestigationAssistantQuery.all():query;List<InvestigationAssistantRecord> result=new ArrayList<InvestigationAssistantRecord>();
  for(InvestigationAssistantRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<InvestigationAssistantRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<InvestigationAssistantRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}