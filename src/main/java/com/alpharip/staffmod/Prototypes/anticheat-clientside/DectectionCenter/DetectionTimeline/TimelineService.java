package com.alpharip.staffmod.detectioncenter.timeline;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionTimeline. */
public final class TimelineService {
 private final TimelineRepository repository; private final AtomicLong sequence=new AtomicLong();
 public TimelineService(){this(2000);} public TimelineService(int capacity){repository=new TimelineRepository(capacity);}
 public TimelineRecord record(String kind,String payload,long timestampMillis){
  TimelineRecord value=new TimelineRecord("Timeline-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionTimeline record");
  return value;
 }
 public TimelineRecord recordTimelineEvent(long timestampMillis, String eventType, String details){return record(eventType, details, timestampMillis);}
 public List<TimelineRecord> search(TimelineQuery query){return repository.query(query);}
 public List<TimelineRecord> snapshot(){return repository.snapshot();}
 public TimelineAnalytics.Report analyze(){return new TimelineAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public TimelineRepository getRepository(){return repository;}
}