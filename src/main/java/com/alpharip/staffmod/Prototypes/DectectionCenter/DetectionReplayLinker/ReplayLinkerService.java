package com.alpharip.staffmod.detectioncenter.replaylinker;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionReplayLinker. */
public final class ReplayLinkerService {
 private final ReplayLinkerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ReplayLinkerService(){this(2000);} public ReplayLinkerService(int capacity){repository=new ReplayLinkerRepository(capacity);}
 public ReplayLinkerRecord record(String kind,String payload,long timestampMillis){
  ReplayLinkerRecord value=new ReplayLinkerRecord("ReplayLinker-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionReplayLinker record");
  return value;
 }
 public ReplayLinkerRecord linkReplay(long timestampMillis, String detectionId, String replayReference){return record(detectionId, replayReference, timestampMillis);}
 public List<ReplayLinkerRecord> search(ReplayLinkerQuery query){return repository.query(query);}
 public List<ReplayLinkerRecord> snapshot(){return repository.snapshot();}
 public ReplayLinkerAnalytics.Report analyze(){return new ReplayLinkerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ReplayLinkerRepository getRepository(){return repository;}
}