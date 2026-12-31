package com.alpharip.staffmod.detectioncenter.performancemonitor;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionPerformanceMonitor. */
public final class PerformanceMonitorService {
 private final PerformanceMonitorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public PerformanceMonitorService(){this(2000);} public PerformanceMonitorService(int capacity){repository=new PerformanceMonitorRepository(capacity);}
 public PerformanceMonitorRecord record(String kind,String payload,long timestampMillis){
  PerformanceMonitorRecord value=new PerformanceMonitorRecord("PerformanceMonitor-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionPerformanceMonitor record");
  return value;
 }
 public PerformanceMonitorRecord recordDurationSample(long timestampMillis, String operation, long nanos){return record(operation, Long.toString(nanos), timestampMillis);}
 public List<PerformanceMonitorRecord> search(PerformanceMonitorQuery query){return repository.query(query);}
 public List<PerformanceMonitorRecord> snapshot(){return repository.snapshot();}
 public PerformanceMonitorAnalytics.Report analyze(){return new PerformanceMonitorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public PerformanceMonitorRepository getRepository(){return repository;}
}