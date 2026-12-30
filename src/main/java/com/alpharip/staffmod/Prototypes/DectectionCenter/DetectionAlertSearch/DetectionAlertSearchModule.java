package com.alpharip.staffmod.detectioncenter.alertsearch;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertSearchModule extends DetectionCenterModule {
 private final DetectionAlertSearchValidator validator=new DetectionAlertSearchValidator();
 private final AlertSearchService service=new AlertSearchService();
 private final AlertSearchEngine engine=new AlertSearchEngine();
 public DetectionAlertSearchModule(DetectionCenterBus bus){super("DetectionAlertSearch","alerts",bus);}
 public AlertSearchService getService(){return service;}
 public AlertSearchEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}