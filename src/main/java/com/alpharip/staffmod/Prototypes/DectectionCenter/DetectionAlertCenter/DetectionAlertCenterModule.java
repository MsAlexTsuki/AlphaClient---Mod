package com.alpharip.staffmod.detectioncenter.alertcenter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertCenterModule extends DetectionCenterModule {
 private final DetectionAlertCenterValidator validator=new DetectionAlertCenterValidator();
 private final AlertCenterService service=new AlertCenterService();
 private final AlertCenterEngine engine=new AlertCenterEngine();
 public DetectionAlertCenterModule(DetectionCenterBus bus){super("DetectionAlertCenter","alerts",bus);}
 public AlertCenterService getService(){return service;}
 public AlertCenterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}