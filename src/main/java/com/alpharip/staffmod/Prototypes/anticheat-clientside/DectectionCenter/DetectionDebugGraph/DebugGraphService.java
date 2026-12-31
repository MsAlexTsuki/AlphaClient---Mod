package com.alpharip.staffmod.detectioncenter.debuggraph;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionDebugGraph. */
public final class DebugGraphService {
 private final DebugGraphRepository repository; private final AtomicLong sequence=new AtomicLong();
 public DebugGraphService(){this(2000);} public DebugGraphService(int capacity){repository=new DebugGraphRepository(capacity);}
 public DebugGraphRecord record(String kind,String payload,long timestampMillis){
  DebugGraphRecord value=new DebugGraphRecord("DebugGraph-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionDebugGraph record");
  return value;
 }
 public DebugGraphRecord recordGraphPoint(long timestampMillis, String series, double value){return record(series, Double.toString(value), timestampMillis);}
 public List<DebugGraphRecord> search(DebugGraphQuery query){return repository.query(query);}
 public List<DebugGraphRecord> snapshot(){return repository.snapshot();}
 public DebugGraphAnalytics.Report analyze(){return new DebugGraphAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public DebugGraphRepository getRepository(){return repository;}
}