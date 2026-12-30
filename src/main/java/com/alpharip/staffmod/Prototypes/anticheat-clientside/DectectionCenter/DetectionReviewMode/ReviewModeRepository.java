package com.alpharip.staffmod.detectioncenter.reviewmode;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionReviewMode records. */
public final class ReviewModeRepository {
 private final int capacity; private final LinkedHashMap<String,ReviewModeRecord> records=new LinkedHashMap<String,ReviewModeRecord>();
 public ReviewModeRepository(){this(2000);}
 public ReviewModeRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ReviewModeRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ReviewModeRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ReviewModeRecord> query(ReviewModeQuery query){
  ReviewModeQuery actual=query==null?ReviewModeQuery.all():query;List<ReviewModeRecord> result=new ArrayList<ReviewModeRecord>();
  for(ReviewModeRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ReviewModeRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ReviewModeRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}