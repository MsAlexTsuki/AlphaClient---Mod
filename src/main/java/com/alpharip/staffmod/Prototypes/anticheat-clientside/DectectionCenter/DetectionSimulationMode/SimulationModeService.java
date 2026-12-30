package com.alpharip.staffmod.detectioncenter.simulationmode;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionSimulationMode. */
public final class SimulationModeService {
 private final SimulationModeRepository repository; private final AtomicLong sequence=new AtomicLong();
 public SimulationModeService(){this(2000);} public SimulationModeService(int capacity){repository=new SimulationModeRepository(capacity);}
 public SimulationModeRecord record(String kind,String payload,long timestampMillis){
  SimulationModeRecord value=new SimulationModeRecord("SimulationMode-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionSimulationMode record");
  return value;
 }
 public SimulationModeRecord recordSimulation(long timestampMillis, String sessionId, String event, String outcome){return record(sessionId, event + "|" + outcome, timestampMillis);}
 public List<SimulationModeRecord> search(SimulationModeQuery query){return repository.query(query);}
 public List<SimulationModeRecord> snapshot(){return repository.snapshot();}
 public SimulationModeAnalytics.Report analyze(){return new SimulationModeAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public SimulationModeRepository getRepository(){return repository;}
}