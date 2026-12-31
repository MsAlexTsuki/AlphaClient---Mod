package com.alpharip.staffmod.detectioncenter.contextwindow;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionContextWindow. */
public final class ContextWindowService {
 private final ContextWindowRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ContextWindowService(){this(2000);} public ContextWindowService(int capacity){repository=new ContextWindowRepository(capacity);}
 public ContextWindowRecord record(String kind,String payload,long timestampMillis){
  ContextWindowRecord value=new ContextWindowRecord("ContextWindow-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionContextWindow record");
  return value;
 }
 public ContextWindowRecord appendContext(long timestampMillis, String source, String context){return record(source, context, timestampMillis);}
 public List<ContextWindowRecord> search(ContextWindowQuery query){return repository.query(query);}
 public List<ContextWindowRecord> snapshot(){return repository.snapshot();}
 public ContextWindowAnalytics.Report analyze(){return new ContextWindowAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ContextWindowRepository getRepository(){return repository;}
}