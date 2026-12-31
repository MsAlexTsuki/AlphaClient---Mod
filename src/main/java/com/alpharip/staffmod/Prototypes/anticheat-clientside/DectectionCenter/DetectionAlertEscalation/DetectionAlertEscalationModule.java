package com.alpharip.staffmod.detectioncenter.alertescalation;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertEscalationModule extends DetectionCenterModule {
 private final DetectionAlertEscalationValidator validator=new DetectionAlertEscalationValidator();
 private final AlertEscalationService service=new AlertEscalationService();
 private final AlertEscalationEngine engine=new AlertEscalationEngine();
 public DetectionAlertEscalationModule(DetectionCenterBus bus){super("DetectionAlertEscalation","alerts",bus);}
 public AlertEscalationService getService(){return service;}
 public AlertEscalationEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}