package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionPerformanceProfiler. */
public final class PerformanceProfilerService {
 private final PerformanceProfilerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public PerformanceProfilerService(){this(2000);} public PerformanceProfilerService(int capacity){repository=new PerformanceProfilerRepository(capacity);}
 public PerformanceProfilerRecord record(String kind,String payload,long timestampMillis){
  PerformanceProfilerRecord value=new PerformanceProfilerRecord("PerformanceProfiler-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionPerformanceProfiler record");
  return value;
 }
 public PerformanceProfilerRecord recordOperation(long timestampMillis, String operation, long nanos){return record(operation, Long.toString(nanos), timestampMillis);}
 public List<PerformanceProfilerRecord> search(PerformanceProfilerQuery query){return repository.query(query);}
 public List<PerformanceProfilerRecord> snapshot(){return repository.snapshot();}
 public PerformanceProfilerAnalytics.Report analyze(){return new PerformanceProfilerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public PerformanceProfilerRepository getRepository(){return repository;}
}