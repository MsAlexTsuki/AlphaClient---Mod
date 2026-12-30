package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionThresholdSimulatorModule extends DetectionCenterModule {
 private final DetectionThresholdSimulatorValidator validator=new DetectionThresholdSimulatorValidator();
 private final ThresholdSimulatorService service=new ThresholdSimulatorService();
 private final ThresholdSimulatorEngine engine=new ThresholdSimulatorEngine();
 public DetectionThresholdSimulatorModule(DetectionCenterBus bus){super("DetectionThresholdSimulator","simulation",bus);}
 public ThresholdSimulatorService getService(){return service;}
 public ThresholdSimulatorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}