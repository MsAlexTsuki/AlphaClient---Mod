package com.alpharip.staffmod.detectioncenter.debugger;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionDebugger records. */
public final class DebuggerRepository {
 private final int capacity; private final LinkedHashMap<String,DebuggerRecord> records=new LinkedHashMap<String,DebuggerRecord>();
 public DebuggerRepository(){this(2000);}
 public DebuggerRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(DebuggerRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized DebuggerRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<DebuggerRecord> query(DebuggerQuery query){
  DebuggerQuery actual=query==null?DebuggerQuery.all():query;List<DebuggerRecord> result=new ArrayList<DebuggerRecord>();
  for(DebuggerRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<DebuggerRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<DebuggerRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}