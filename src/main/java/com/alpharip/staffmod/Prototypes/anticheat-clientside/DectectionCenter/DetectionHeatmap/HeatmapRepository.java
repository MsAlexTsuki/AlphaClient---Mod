package com.alpharip.staffmod.detectioncenter.heatmap;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionHeatmap records. */
public final class HeatmapRepository {
 private final int capacity; private final LinkedHashMap<String,HeatmapRecord> records=new LinkedHashMap<String,HeatmapRecord>();
 public HeatmapRepository(){this(2000);}
 public HeatmapRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(HeatmapRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized HeatmapRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<HeatmapRecord> query(HeatmapQuery query){
  HeatmapQuery actual=query==null?HeatmapQuery.all():query;List<HeatmapRecord> result=new ArrayList<HeatmapRecord>();
  for(HeatmapRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<HeatmapRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<HeatmapRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}