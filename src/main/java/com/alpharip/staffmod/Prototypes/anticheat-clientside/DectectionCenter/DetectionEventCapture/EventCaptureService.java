package com.alpharip.staffmod.detectioncenter.eventcapture;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEventCapture. */
public final class EventCaptureService {
 private final EventCaptureRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EventCaptureService(){this(2000);} public EventCaptureService(int capacity){repository=new EventCaptureRepository(capacity);}
 public EventCaptureRecord record(String kind,String payload,long timestampMillis){
  EventCaptureRecord value=new EventCaptureRecord("EventCapture-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEventCapture record");
  return value;
 }
 public EventCaptureRecord captureEvent(long timestampMillis, String eventType, String details){return record(eventType, details, timestampMillis);}
 public List<EventCaptureRecord> search(EventCaptureQuery query){return repository.query(query);}
 public List<EventCaptureRecord> snapshot(){return repository.snapshot();}
 public EventCaptureAnalytics.Report analyze(){return new EventCaptureAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EventCaptureRepository getRepository(){return repository;}
}