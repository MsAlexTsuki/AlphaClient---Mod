package com.alpharip.staffmod.detectioncenter.alerthistory;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertHistoryModule extends DetectionCenterModule {
 private final DetectionAlertHistoryValidator validator=new DetectionAlertHistoryValidator();
 private final AlertHistoryService service=new AlertHistoryService();
 private final AlertHistoryEngine engine=new AlertHistoryEngine();
 public DetectionAlertHistoryModule(DetectionCenterBus bus){super("DetectionAlertHistory","alerts",bus);}
 public AlertHistoryService getService(){return service;}
 public AlertHistoryEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}