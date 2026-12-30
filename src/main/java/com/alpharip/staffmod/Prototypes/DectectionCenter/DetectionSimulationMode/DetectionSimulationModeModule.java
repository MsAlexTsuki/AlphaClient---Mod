package com.alpharip.staffmod.detectioncenter.simulationmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionSimulationModeModule extends DetectionCenterModule {
 private final DetectionSimulationModeValidator validator=new DetectionSimulationModeValidator();
 private final SimulationModeService service=new SimulationModeService();
 private final SimulationModeEngine engine=new SimulationModeEngine();
 public DetectionSimulationModeModule(DetectionCenterBus bus){super("DetectionSimulationMode","simulation",bus);}
 public SimulationModeService getService(){return service;}
 public SimulationModeEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}