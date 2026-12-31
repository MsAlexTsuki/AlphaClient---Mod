package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionEvidenceAutoLinker records. */
public final class EvidenceAutoLinkerRepository {
 private final int capacity; private final LinkedHashMap<String,EvidenceAutoLinkerRecord> records=new LinkedHashMap<String,EvidenceAutoLinkerRecord>();
 public EvidenceAutoLinkerRepository(){this(2000);}
 public EvidenceAutoLinkerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(EvidenceAutoLinkerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized EvidenceAutoLinkerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<EvidenceAutoLinkerRecord> query(EvidenceAutoLinkerQuery query){
  EvidenceAutoLinkerQuery actual=query==null?EvidenceAutoLinkerQuery.all():query;List<EvidenceAutoLinkerRecord> result=new ArrayList<EvidenceAutoLinkerRecord>();
  for(EvidenceAutoLinkerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<EvidenceAutoLinkerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<EvidenceAutoLinkerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}