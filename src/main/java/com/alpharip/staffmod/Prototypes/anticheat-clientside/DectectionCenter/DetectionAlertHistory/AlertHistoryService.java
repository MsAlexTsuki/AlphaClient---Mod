package com.alpharip.staffmod.detectioncenter.alerthistory;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertHistory. */
public final class AlertHistoryService {
 private final AlertHistoryRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertHistoryService(){this(2000);} public AlertHistoryService(int capacity){repository=new AlertHistoryRepository(capacity);}
 public AlertHistoryRecord record(String kind,String payload,long timestampMillis){
  AlertHistoryRecord value=new AlertHistoryRecord("AlertHistory-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertHistory record");
  return value;
 }
 public AlertHistoryRecord appendHistory(long timestampMillis, String eventType, String details){return record(eventType, details, timestampMillis);}
 public List<AlertHistoryRecord> search(AlertHistoryQuery query){return repository.query(query);}
 public List<AlertHistoryRecord> snapshot(){return repository.snapshot();}
 public AlertHistoryAnalytics.Report analyze(){return new AlertHistoryAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertHistoryRepository getRepository(){return repository;}
}