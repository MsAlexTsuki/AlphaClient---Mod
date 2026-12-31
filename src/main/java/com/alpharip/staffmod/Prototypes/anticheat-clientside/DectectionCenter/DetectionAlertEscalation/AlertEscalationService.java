package com.alpharip.staffmod.detectioncenter.alertescalation;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertEscalation. */
public final class AlertEscalationService {
 private final AlertEscalationRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertEscalationService(){this(2000);} public AlertEscalationService(int capacity){repository=new AlertEscalationRepository(capacity);}
 public AlertEscalationRecord record(String kind,String payload,long timestampMillis){
  AlertEscalationRecord value=new AlertEscalationRecord("AlertEscalation-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertEscalation record");
  return value;
 }
 public AlertEscalationRecord recordEscalation(long timestampMillis, String alertId, String level){return record(level, alertId, timestampMillis);}
 public List<AlertEscalationRecord> search(AlertEscalationQuery query){return repository.query(query);}
 public List<AlertEscalationRecord> snapshot(){return repository.snapshot();}
 public AlertEscalationAnalytics.Report analyze(){return new AlertEscalationAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertEscalationRepository getRepository(){return repository;}
}