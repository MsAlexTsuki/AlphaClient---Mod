package com.alpharip.staffmod.detectioncenter.graph;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionGraph records. */
public final class GraphRepository {
 private final int capacity; private final LinkedHashMap<String,GraphRecord> records=new LinkedHashMap<String,GraphRecord>();
 public GraphRepository(){this(2000);}
 public GraphRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(GraphRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized GraphRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<GraphRecord> query(GraphQuery query){
  GraphQuery actual=query==null?GraphQuery.all():query;List<GraphRecord> result=new ArrayList<GraphRecord>();
  for(GraphRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<GraphRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<GraphRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}