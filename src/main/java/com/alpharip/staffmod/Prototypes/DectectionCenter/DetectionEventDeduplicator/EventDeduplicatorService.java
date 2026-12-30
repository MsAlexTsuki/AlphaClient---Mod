package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEventDeduplicator. */
public final class EventDeduplicatorService {
 private final EventDeduplicatorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EventDeduplicatorService(){this(2000);} public EventDeduplicatorService(int capacity){repository=new EventDeduplicatorRepository(capacity);}
 public EventDeduplicatorRecord record(String kind,String payload,long timestampMillis){
  EventDeduplicatorRecord value=new EventDeduplicatorRecord("EventDeduplicator-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEventDeduplicator record");
  return value;
 }
 public EventDeduplicatorRecord recordDeduplication(long timestampMillis, String eventId, boolean firstOccurrence){return record(firstOccurrence ? "FIRST" : "DUPLICATE", eventId, timestampMillis);}
 public List<EventDeduplicatorRecord> search(EventDeduplicatorQuery query){return repository.query(query);}
 public List<EventDeduplicatorRecord> snapshot(){return repository.snapshot();}
 public EventDeduplicatorAnalytics.Report analyze(){return new EventDeduplicatorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EventDeduplicatorRepository getRepository(){return repository;}
}