package com.alpharip.staffmod.detectioncenter.trainingmode;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionTrainingMode. */
public final class TrainingModeService {
 private final TrainingModeRepository repository; private final AtomicLong sequence=new AtomicLong();
 public TrainingModeService(){this(2000);} public TrainingModeService(int capacity){repository=new TrainingModeRepository(capacity);}
 public TrainingModeRecord record(String kind,String payload,long timestampMillis){
  TrainingModeRecord value=new TrainingModeRecord("TrainingMode-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionTrainingMode record");
  return value;
 }
 public TrainingModeRecord recordTrainingAttempt(long timestampMillis, String scenario, double score){return record(scenario, Double.toString(score), timestampMillis);}
 public List<TrainingModeRecord> search(TrainingModeQuery query){return repository.query(query);}
 public List<TrainingModeRecord> snapshot(){return repository.snapshot();}
 public TrainingModeAnalytics.Report analyze(){return new TrainingModeAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public TrainingModeRepository getRepository(){return repository;}
}