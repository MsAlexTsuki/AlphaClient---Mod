package com.alpharip.staffmod.detectioncenter.alertlevels;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertLevelsModule extends DetectionCenterModule {
 private final DetectionAlertLevelsValidator validator=new DetectionAlertLevelsValidator();
 private final AlertLevelsService service=new AlertLevelsService();
 private final AlertLevelsEngine engine=new AlertLevelsEngine();
 public DetectionAlertLevelsModule(DetectionCenterBus bus){super("DetectionAlertLevels","alerts",bus);}
 public AlertLevelsService getService(){return service;}
 public AlertLevelsEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}