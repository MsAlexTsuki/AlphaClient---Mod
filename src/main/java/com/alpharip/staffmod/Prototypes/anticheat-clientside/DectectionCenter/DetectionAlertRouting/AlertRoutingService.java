package com.alpharip.staffmod.detectioncenter.alertrouting;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertRouting. */
public final class AlertRoutingService {
 private final AlertRoutingRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertRoutingService(){this(2000);} public AlertRoutingService(int capacity){repository=new AlertRoutingRepository(capacity);}
 public AlertRoutingRecord record(String kind,String payload,long timestampMillis){
  AlertRoutingRecord value=new AlertRoutingRecord("AlertRouting-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertRouting record");
  return value;
 }
 public AlertRoutingRecord recordRoute(long timestampMillis, String level, String destination){return record(level, destination, timestampMillis);}
 public List<AlertRoutingRecord> search(AlertRoutingQuery query){return repository.query(query);}
 public List<AlertRoutingRecord> snapshot(){return repository.snapshot();}
 public AlertRoutingAnalytics.Report analyze(){return new AlertRoutingAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertRoutingRepository getRepository(){return repository;}
}