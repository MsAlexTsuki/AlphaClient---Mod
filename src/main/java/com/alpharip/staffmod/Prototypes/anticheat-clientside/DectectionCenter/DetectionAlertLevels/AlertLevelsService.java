package com.alpharip.staffmod.detectioncenter.alertlevels;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionAlertLevels. */
public final class AlertLevelsService {
 private final AlertLevelsRepository repository; private final AtomicLong sequence=new AtomicLong();
 public AlertLevelsService(){this(2000);} public AlertLevelsService(int capacity){repository=new AlertLevelsRepository(capacity);}
 public AlertLevelsRecord record(String kind,String payload,long timestampMillis){
  AlertLevelsRecord value=new AlertLevelsRecord("AlertLevels-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionAlertLevels record");
  return value;
 }
 public AlertLevelsRecord recordLevel(long timestampMillis, String level, String alertId){return record(level, alertId, timestampMillis);}
 public List<AlertLevelsRecord> search(AlertLevelsQuery query){return repository.query(query);}
 public List<AlertLevelsRecord> snapshot(){return repository.snapshot();}
 public AlertLevelsAnalytics.Report analyze(){return new AlertLevelsAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public AlertLevelsRepository getRepository(){return repository;}
}