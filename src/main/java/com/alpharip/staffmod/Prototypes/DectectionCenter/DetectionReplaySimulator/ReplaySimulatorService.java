package com.alpharip.staffmod.detectioncenter.replaysimulator;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionReplaySimulator. */
public final class ReplaySimulatorService {
 private final ReplaySimulatorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ReplaySimulatorService(){this(2000);} public ReplaySimulatorService(int capacity){repository=new ReplaySimulatorRepository(capacity);}
 public ReplaySimulatorRecord record(String kind,String payload,long timestampMillis){
  ReplaySimulatorRecord value=new ReplaySimulatorRecord("ReplaySimulator-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionReplaySimulator record");
  return value;
 }
 public ReplaySimulatorRecord recordReplaySample(long timestampMillis, String frameId, double value){return record(frameId, Double.toString(value), timestampMillis);}
 public List<ReplaySimulatorRecord> search(ReplaySimulatorQuery query){return repository.query(query);}
 public List<ReplaySimulatorRecord> snapshot(){return repository.snapshot();}
 public ReplaySimulatorAnalytics.Report analyze(){return new ReplaySimulatorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ReplaySimulatorRepository getRepository(){return repository;}
}