package com.alpharip.staffmod.detectioncenter.debugoverlay;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionDebugOverlay. */
public final class DebugOverlayService {
 private final DebugOverlayRepository repository; private final AtomicLong sequence=new AtomicLong();
 public DebugOverlayService(){this(2000);} public DebugOverlayService(int capacity){repository=new DebugOverlayRepository(capacity);}
 public DebugOverlayRecord record(String kind,String payload,long timestampMillis){
  DebugOverlayRecord value=new DebugOverlayRecord("DebugOverlay-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionDebugOverlay record");
  return value;
 }
 public DebugOverlayRecord setOverlayValue(long timestampMillis, String key, String value){return record(key, value, timestampMillis);}
 public List<DebugOverlayRecord> search(DebugOverlayQuery query){return repository.query(query);}
 public List<DebugOverlayRecord> snapshot(){return repository.snapshot();}
 public DebugOverlayAnalytics.Report analyze(){return new DebugOverlayAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public DebugOverlayRepository getRepository(){return repository;}
}