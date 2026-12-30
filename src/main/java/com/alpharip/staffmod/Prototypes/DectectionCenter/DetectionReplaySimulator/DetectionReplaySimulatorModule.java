package com.alpharip.staffmod.detectioncenter.replaysimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionReplaySimulatorModule extends DetectionCenterModule {
 private final DetectionReplaySimulatorValidator validator=new DetectionReplaySimulatorValidator();
 private final ReplaySimulatorService service=new ReplaySimulatorService();
 private final ReplaySimulatorEngine engine=new ReplaySimulatorEngine();
 public DetectionReplaySimulatorModule(DetectionCenterBus bus){super("DetectionReplaySimulator","replay",bus);}
 public ReplaySimulatorService getService(){return service;}
 public ReplaySimulatorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}