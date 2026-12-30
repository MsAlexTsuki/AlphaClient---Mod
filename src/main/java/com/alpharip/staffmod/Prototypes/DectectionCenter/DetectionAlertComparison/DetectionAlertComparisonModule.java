package com.alpharip.staffmod.detectioncenter.alertcomparison;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionAlertComparisonModule extends DetectionCenterModule {
 private final DetectionAlertComparisonValidator validator=new DetectionAlertComparisonValidator();
 private final AlertComparisonService service=new AlertComparisonService();
 private final AlertComparisonEngine engine=new AlertComparisonEngine();
 public DetectionAlertComparisonModule(DetectionCenterBus bus){super("DetectionAlertComparison","alerts",bus);}
 public AlertComparisonService getService(){return service;}
 public AlertComparisonEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}