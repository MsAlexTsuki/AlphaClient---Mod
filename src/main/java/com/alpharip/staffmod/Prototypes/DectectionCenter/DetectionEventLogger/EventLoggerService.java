package com.alpharip.staffmod.detectioncenter.eventlogger;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEventLogger. */
public final class EventLoggerService {
 private final EventLoggerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EventLoggerService(){this(2000);} public EventLoggerService(int capacity){repository=new EventLoggerRepository(capacity);}
 public EventLoggerRecord record(String kind,String payload,long timestampMillis){
  EventLoggerRecord value=new EventLoggerRecord("EventLogger-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEventLogger record");
  return value;
 }
 public EventLoggerRecord log(long timestampMillis, String level, String message){return record(level, message, timestampMillis);}
 public List<EventLoggerRecord> search(EventLoggerQuery query){return repository.query(query);}
 public List<EventLoggerRecord> snapshot(){return repository.snapshot();}
 public EventLoggerAnalytics.Report analyze(){return new EventLoggerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EventLoggerRepository getRepository(){return repository;}
}