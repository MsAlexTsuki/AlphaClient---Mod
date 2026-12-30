package com.alpharip.staffmod.detectioncenter.ignorelist;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionIgnoreList. */
public final class IgnoreListService {
 private final IgnoreListRepository repository; private final AtomicLong sequence=new AtomicLong();
 public IgnoreListService(){this(2000);} public IgnoreListService(int capacity){repository=new IgnoreListRepository(capacity);}
 public IgnoreListRecord record(String kind,String payload,long timestampMillis){
  IgnoreListRecord value=new IgnoreListRecord("IgnoreList-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionIgnoreList record");
  return value;
 }
 public IgnoreListRecord recordIgnoreChange(long timestampMillis, String identifier, String action){return record(action, identifier, timestampMillis);}
 public List<IgnoreListRecord> search(IgnoreListQuery query){return repository.query(query);}
 public List<IgnoreListRecord> snapshot(){return repository.snapshot();}
 public IgnoreListAnalytics.Report analyze(){return new IgnoreListAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public IgnoreListRepository getRepository(){return repository;}
}