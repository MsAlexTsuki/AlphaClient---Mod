package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionCPUProfiler. */
public final class CPUProfilerService {
 private final CPUProfilerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public CPUProfilerService(){this(2000);} public CPUProfilerService(int capacity){repository=new CPUProfilerRepository(capacity);}
 public CPUProfilerRecord record(String kind,String payload,long timestampMillis){
  CPUProfilerRecord value=new CPUProfilerRecord("CPUProfiler-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionCPUProfiler record");
  return value;
 }
 public CPUProfilerRecord recordCpuSample(long timestampMillis, double cpuPercent){return record("CPU_PERCENT", Double.toString(cpuPercent), timestampMillis);}
 public List<CPUProfilerRecord> search(CPUProfilerQuery query){return repository.query(query);}
 public List<CPUProfilerRecord> snapshot(){return repository.snapshot();}
 public CPUProfilerAnalytics.Report analyze(){return new CPUProfilerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public CPUProfilerRepository getRepository(){return repository;}
}