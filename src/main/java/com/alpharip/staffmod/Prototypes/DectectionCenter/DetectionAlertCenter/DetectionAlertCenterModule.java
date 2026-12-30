package com.alpharip.staffmod.detectioncenter.alertcenter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionAlertCenterModule extends DetectionCenterModule {
 private final DetectionAlertCenterValidator validator=new DetectionAlertCenterValidator();
 private final AlertCenterService service=new AlertCenterService();
 public DetectionAlertCenterModule(DetectionCenterBus bus){super("DetectionAlertCenter","alerts",bus);}
 public AlertCenterService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}