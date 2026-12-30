package com.alpharip.staffmod.detectioncenter.alertsuppression;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertSuppression. */
public final class AlertSuppressionService {
 private final AlertSuppressionRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertSuppressionService(){this(2000);} public AlertSuppressionService(int capacity){repository=new AlertSuppressionRepository(capacity);}
 public AlertSuppressionRecord record(String kind,String payload,long timestampMillis){
  AlertSuppressionRecord value=new AlertSuppressionRecord("AlertSuppression-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertSuppression record");
  return value;
 }
 public AlertSuppressionRecord recordSuppression(long timestampMillis, String alertKey, String reason){return record(alertKey, reason, timestampMillis);}
 public List<AlertSuppressionRecord> search(AlertSuppressionQuery query){return repository.query(query);}
 public List<AlertSuppressionRecord> snapshot(){return repository.snapshot();}
 public AlertSuppressionAnalytics.Report analyze(){return new AlertSuppressionAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertSuppressionRepository getRepository(){return repository;}
}