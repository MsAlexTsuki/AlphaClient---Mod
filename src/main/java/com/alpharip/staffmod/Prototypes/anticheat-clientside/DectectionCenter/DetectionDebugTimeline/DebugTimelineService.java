package com.alpharip.staffmod.detectioncenter.debugtimeline;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionDebugTimeline. */
public final class DebugTimelineService {
 private final DebugTimelineRepository repository; private final AtomicLong sequence=new AtomicLong();
 public DebugTimelineService(){this(2000);} public DebugTimelineService(int capacity){repository=new DebugTimelineRepository(capacity);}
 public DebugTimelineRecord record(String kind,String payload,long timestampMillis){
  DebugTimelineRecord value=new DebugTimelineRecord("DebugTimeline-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionDebugTimeline record");
  return value;
 }
 public DebugTimelineRecord mark(long timestampMillis, String label, String detail){return record(label, detail, timestampMillis);}
 public List<DebugTimelineRecord> search(DebugTimelineQuery query){return repository.query(query);}
 public List<DebugTimelineRecord> snapshot(){return repository.snapshot();}
 public DebugTimelineAnalytics.Report analyze(){return new DebugTimelineAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public DebugTimelineRepository getRepository(){return repository;}
}