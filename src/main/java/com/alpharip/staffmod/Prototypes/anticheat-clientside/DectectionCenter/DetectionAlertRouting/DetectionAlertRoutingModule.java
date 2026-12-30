package com.alpharip.staffmod.detectioncenter.alertrouting;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertRoutingModule extends DetectionCenterModule {
 private final DetectionAlertRoutingValidator validator=new DetectionAlertRoutingValidator();
 private final AlertRoutingService service=new AlertRoutingService();
 private final AlertRoutingEngine engine=new AlertRoutingEngine();
 public DetectionAlertRoutingModule(DetectionCenterBus bus){super("DetectionAlertRouting","alerts",bus);}
 public AlertRoutingService getService(){return service;}
 public AlertRoutingEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}