package com.alpharip.staffmod.detectioncenter.trainingmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionTrainingModeModule extends DetectionCenterModule {
 private final DetectionTrainingModeValidator validator=new DetectionTrainingModeValidator();
 private final TrainingModeService service=new TrainingModeService();
 private final TrainingModeEngine engine=new TrainingModeEngine();
 public DetectionTrainingModeModule(DetectionCenterBus bus){super("DetectionTrainingMode","training",bus);}
 public TrainingModeService getService(){return service;}
 public TrainingModeEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}