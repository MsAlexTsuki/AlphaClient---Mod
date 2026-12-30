package com.alpharip.staffmod.detectioncenter.exporter;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionExporter records. */
public final class ExporterRepository {
 private final int capacity; private final LinkedHashMap<String,ExporterRecord> records=new LinkedHashMap<String,ExporterRecord>();
 public ExporterRepository(){this(2000);}
 public ExporterRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ExporterRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ExporterRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ExporterRecord> query(ExporterQuery query){
  ExporterQuery actual=query==null?ExporterQuery.all():query;List<ExporterRecord> result=new ArrayList<ExporterRecord>();
  for(ExporterRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ExporterRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ExporterRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}