package com.alpharip.staffmod.detectioncenter.privacyfilter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionPrivacyFilterModule extends DetectionCenterModule {
 private final DetectionPrivacyFilterValidator validator=new DetectionPrivacyFilterValidator();
 private final PrivacyFilterService service=new PrivacyFilterService();
 private final PrivacyFilterEngine engine=new PrivacyFilterEngine();
 public DetectionPrivacyFilterModule(DetectionCenterBus bus){super("DetectionPrivacyFilter","privacy",bus);}
 public PrivacyFilterService getService(){return service;}
 public PrivacyFilterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}