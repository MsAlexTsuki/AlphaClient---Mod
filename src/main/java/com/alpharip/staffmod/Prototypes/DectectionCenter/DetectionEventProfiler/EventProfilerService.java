package com.alpharip.staffmod.detectioncenter.eventprofiler;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEventProfiler. */
public final class EventProfilerService {
 private final EventProfilerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EventProfilerService(){this(2000);} public EventProfilerService(int capacity){repository=new EventProfilerRepository(capacity);}
 public EventProfilerRecord record(String kind,String payload,long timestampMillis){
  EventProfilerRecord value=new EventProfilerRecord("EventProfiler-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEventProfiler record");
  return value;
 }
 public EventProfilerRecord recordEventMetric(long timestampMillis, String eventName, long amount){return record(eventName, Long.toString(amount), timestampMillis);}
 public List<EventProfilerRecord> search(EventProfilerQuery query){return repository.query(query);}
 public List<EventProfilerRecord> snapshot(){return repository.snapshot();}
 public EventProfilerAnalytics.Report analyze(){return new EventProfilerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EventProfilerRepository getRepository(){return repository;}
}