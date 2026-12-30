package com.alpharip.staffmod.detectioncenter.eventaggregator;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEventAggregator. */
public final class EventAggregatorService {
 private final EventAggregatorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EventAggregatorService(){this(2000);} public EventAggregatorService(int capacity){repository=new EventAggregatorRepository(capacity);}
 public EventAggregatorRecord record(String kind,String payload,long timestampMillis){
  EventAggregatorRecord value=new EventAggregatorRecord("EventAggregator-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEventAggregator record");
  return value;
 }
 public EventAggregatorRecord aggregateEvent(long timestampMillis, String eventType, long amount){return record(eventType, Long.toString(amount), timestampMillis);}
 public List<EventAggregatorRecord> search(EventAggregatorQuery query){return repository.query(query);}
 public List<EventAggregatorRecord> snapshot(){return repository.snapshot();}
 public EventAggregatorAnalytics.Report analyze(){return new EventAggregatorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EventAggregatorRepository getRepository(){return repository;}
}