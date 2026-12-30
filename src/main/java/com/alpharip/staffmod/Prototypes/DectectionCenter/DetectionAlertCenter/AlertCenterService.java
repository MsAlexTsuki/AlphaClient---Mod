package com.alpharip.staffmod.detectioncenter.alertcenter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertCenter. */
public final class AlertCenterService {
 private final AlertCenterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertCenterService(){this(2000);} public AlertCenterService(int capacity){repository=new AlertCenterRepository(capacity);}
 public AlertCenterRecord record(String kind,String payload,long timestampMillis){
  AlertCenterRecord value=new AlertCenterRecord("AlertCenter-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertCenter record");
  return value;
 }
 public AlertCenterRecord addAlert(long timestampMillis, String level, String message){return record(level, message, timestampMillis);}
 public List<AlertCenterRecord> search(AlertCenterQuery query){return repository.query(query);}
 public List<AlertCenterRecord> snapshot(){return repository.snapshot();}
 public AlertCenterAnalytics.Report analyze(){return new AlertCenterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertCenterRepository getRepository(){return repository;}
}