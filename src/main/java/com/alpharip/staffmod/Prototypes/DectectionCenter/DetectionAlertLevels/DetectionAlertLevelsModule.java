package com.alpharip.staffmod.detectioncenter.alertlevels;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionAlertLevelsModule extends DetectionCenterModule {
 private final DetectionAlertLevelsValidator validator=new DetectionAlertLevelsValidator();
 private final AlertLevelsService service=new AlertLevelsService();
 public DetectionAlertLevelsModule(DetectionCenterBus bus){super("DetectionAlertLevels","alerts",bus);}
 public AlertLevelsService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}