package com.alpharip.staffmod.detectioncenter.benchmarksuite;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionBenchmarkSuite. */
public final class BenchmarkSuiteService {
 private final BenchmarkSuiteRepository repository; private final AtomicLong sequence=new AtomicLong();
 public BenchmarkSuiteService(){this(2000);} public BenchmarkSuiteService(int capacity){repository=new BenchmarkSuiteRepository(capacity);}
 public BenchmarkSuiteRecord record(String kind,String payload,long timestampMillis){
  BenchmarkSuiteRecord value=new BenchmarkSuiteRecord("BenchmarkSuite-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionBenchmarkSuite record");
  return value;
 }
 public BenchmarkSuiteRecord recordBenchmark(long timestampMillis, String benchmarkName, double value){return record(benchmarkName, Double.toString(value), timestampMillis);}
 public List<BenchmarkSuiteRecord> search(BenchmarkSuiteQuery query){return repository.query(query);}
 public List<BenchmarkSuiteRecord> snapshot(){return repository.snapshot();}
 public BenchmarkSuiteAnalytics.Report analyze(){return new BenchmarkSuiteAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public BenchmarkSuiteRepository getRepository(){return repository;}
}