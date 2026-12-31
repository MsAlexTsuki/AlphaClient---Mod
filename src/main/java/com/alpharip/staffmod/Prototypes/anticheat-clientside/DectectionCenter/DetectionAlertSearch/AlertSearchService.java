package com.alpharip.staffmod.detectioncenter.alertsearch;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertSearch. */
public final class AlertSearchService {
 private final AlertSearchRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertSearchService(){this(2000);} public AlertSearchService(int capacity){repository=new AlertSearchRepository(capacity);}
 public AlertSearchRecord record(String kind,String payload,long timestampMillis){
  AlertSearchRecord value=new AlertSearchRecord("AlertSearch-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertSearch record");
  return value;
 }
 public AlertSearchRecord indexAlert(long timestampMillis, String alertId, String searchableText){return record(alertId, searchableText, timestampMillis);}
 public List<AlertSearchRecord> search(AlertSearchQuery query){return repository.query(query);}
 public List<AlertSearchRecord> snapshot(){return repository.snapshot();}
 public AlertSearchAnalytics.Report analyze(){return new AlertSearchAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertSearchRepository getRepository(){return repository;}
}