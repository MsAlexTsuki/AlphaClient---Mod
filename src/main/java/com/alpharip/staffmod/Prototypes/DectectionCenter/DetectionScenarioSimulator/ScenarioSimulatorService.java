package com.alpharip.staffmod.detectioncenter.scenariosimulator;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionScenarioSimulator. */
public final class ScenarioSimulatorService {
 private final ScenarioSimulatorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ScenarioSimulatorService(){this(2000);} public ScenarioSimulatorService(int capacity){repository=new ScenarioSimulatorRepository(capacity);}
 public ScenarioSimulatorRecord record(String kind,String payload,long timestampMillis){
  ScenarioSimulatorRecord value=new ScenarioSimulatorRecord("ScenarioSimulator-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionScenarioSimulator record");
  return value;
 }
 public ScenarioSimulatorRecord recordScenario(long timestampMillis, String scenarioId, String outcome, double score){return record(scenarioId, outcome + "|" + score, timestampMillis);}
 public List<ScenarioSimulatorRecord> search(ScenarioSimulatorQuery query){return repository.query(query);}
 public List<ScenarioSimulatorRecord> snapshot(){return repository.snapshot();}
 public ScenarioSimulatorAnalytics.Report analyze(){return new ScenarioSimulatorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ScenarioSimulatorRepository getRepository(){return repository;}
}