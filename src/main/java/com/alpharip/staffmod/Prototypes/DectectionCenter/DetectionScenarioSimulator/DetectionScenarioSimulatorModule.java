package com.alpharip.staffmod.detectioncenter.scenariosimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionScenarioSimulatorModule extends DetectionCenterModule {
 private final DetectionScenarioSimulatorValidator validator=new DetectionScenarioSimulatorValidator();
 private final ScenarioSimulatorService service=new ScenarioSimulatorService();
 private final ScenarioSimulatorEngine engine=new ScenarioSimulatorEngine();
 public DetectionScenarioSimulatorModule(DetectionCenterBus bus){super("DetectionScenarioSimulator","simulation",bus);}
 public ScenarioSimulatorService getService(){return service;}
 public ScenarioSimulatorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}