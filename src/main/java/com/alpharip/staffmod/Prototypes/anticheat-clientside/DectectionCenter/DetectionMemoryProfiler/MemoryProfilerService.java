package com.alpharip.staffmod.detectioncenter.memoryprofiler;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionMemoryProfiler. */
public final class MemoryProfilerService {
 private final MemoryProfilerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public MemoryProfilerService(){this(2000);} public MemoryProfilerService(int capacity){repository=new MemoryProfilerRepository(capacity);}
 public MemoryProfilerRecord record(String kind,String payload,long timestampMillis){
  MemoryProfilerRecord value=new MemoryProfilerRecord("MemoryProfiler-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionMemoryProfiler record");
  return value;
 }
 public MemoryProfilerRecord recordMemorySample(long timestampMillis, long usedBytes){return record("USED_BYTES", Long.toString(usedBytes), timestampMillis);}
 public List<MemoryProfilerRecord> search(MemoryProfilerQuery query){return repository.query(query);}
 public List<MemoryProfilerRecord> snapshot(){return repository.snapshot();}
 public MemoryProfilerAnalytics.Report analyze(){return new MemoryProfilerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public MemoryProfilerRepository getRepository(){return repository;}
}