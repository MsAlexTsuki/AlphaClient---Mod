package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionScreenshotCapture records. */
public final class ScreenshotCaptureRepository {
 private final int capacity; private final LinkedHashMap<String,ScreenshotCaptureRecord> records=new LinkedHashMap<String,ScreenshotCaptureRecord>();
 public ScreenshotCaptureRepository(){this(2000);}
 public ScreenshotCaptureRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ScreenshotCaptureRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ScreenshotCaptureRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ScreenshotCaptureRecord> query(ScreenshotCaptureQuery query){
  ScreenshotCaptureQuery actual=query==null?ScreenshotCaptureQuery.all():query;List<ScreenshotCaptureRecord> result=new ArrayList<ScreenshotCaptureRecord>();
  for(ScreenshotCaptureRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ScreenshotCaptureRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ScreenshotCaptureRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}