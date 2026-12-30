package com.alpharip.staffmod.detectioncenter.alertcomparison;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertComparison. */
public final class AlertComparisonService {
 private final AlertComparisonRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertComparisonService(){this(2000);} public AlertComparisonService(int capacity){repository=new AlertComparisonRepository(capacity);}
 public AlertComparisonRecord record(String kind,String payload,long timestampMillis){
  AlertComparisonRecord value=new AlertComparisonRecord("AlertComparison-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertComparison record");
  return value;
 }
 public AlertComparisonRecord recordComparison(long timestampMillis, String outcome, String detail){return record(outcome, detail, timestampMillis);}
 public List<AlertComparisonRecord> search(AlertComparisonQuery query){return repository.query(query);}
 public List<AlertComparisonRecord> snapshot(){return repository.snapshot();}
 public AlertComparisonAnalytics.Report analyze(){return new AlertComparisonAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertComparisonRepository getRepository(){return repository;}
}