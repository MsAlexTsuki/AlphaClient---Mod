package com.alpharip.staffmod.detectioncenter.alertsuppression;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertSuppressionModule extends DetectionCenterModule {
 private final DetectionAlertSuppressionValidator validator=new DetectionAlertSuppressionValidator();
 private final AlertSuppressionService service=new AlertSuppressionService();
 private final AlertSuppressionEngine engine=new AlertSuppressionEngine();
 public DetectionAlertSuppressionModule(DetectionCenterBus bus){super("DetectionAlertSuppression","alerts",bus);}
 public AlertSuppressionService getService(){return service;}
 public AlertSuppressionEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}