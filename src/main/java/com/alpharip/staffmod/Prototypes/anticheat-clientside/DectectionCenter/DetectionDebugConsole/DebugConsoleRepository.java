package com.alpharip.staffmod.detectioncenter.debugconsole;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionDebugConsole records. */
public final class DebugConsoleRepository {
 private final int capacity; private final LinkedHashMap<String,DebugConsoleRecord> records=new LinkedHashMap<String,DebugConsoleRecord>();
 public DebugConsoleRepository(){this(2000);}
 public DebugConsoleRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(DebugConsoleRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized DebugConsoleRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<DebugConsoleRecord> query(DebugConsoleQuery query){
  DebugConsoleQuery actual=query==null?DebugConsoleQuery.all():query;List<DebugConsoleRecord> result=new ArrayList<DebugConsoleRecord>();
  for(DebugConsoleRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<DebugConsoleRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<DebugConsoleRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}