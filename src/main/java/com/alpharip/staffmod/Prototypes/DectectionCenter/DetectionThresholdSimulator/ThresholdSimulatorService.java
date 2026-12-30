package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionThresholdSimulator. */
public final class ThresholdSimulatorService {
 private final ThresholdSimulatorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ThresholdSimulatorService(){this(2000);} public ThresholdSimulatorService(int capacity){repository=new ThresholdSimulatorRepository(capacity);}
 public ThresholdSimulatorRecord record(String kind,String payload,long timestampMillis){
  ThresholdSimulatorRecord value=new ThresholdSimulatorRecord("ThresholdSimulator-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionThresholdSimulator record");
  return value;
 }
 public ThresholdSimulatorRecord recordThresholdResult(long timestampMillis, String metric, double threshold, double score){return record(metric, threshold + "|" + score, timestampMillis);}
 public List<ThresholdSimulatorRecord> search(ThresholdSimulatorQuery query){return repository.query(query);}
 public List<ThresholdSimulatorRecord> snapshot(){return repository.snapshot();}
 public ThresholdSimulatorAnalytics.Report analyze(){return new ThresholdSimulatorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ThresholdSimulatorRepository getRepository(){return repository;}
}