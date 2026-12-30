package com.alpharip.staffmod.detectioncenter.reviewmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionReviewModeModule extends DetectionCenterModule {
 private final DetectionReviewModeValidator validator=new DetectionReviewModeValidator();
 private final ReviewModeService service=new ReviewModeService();
 private final ReviewModeEngine engine=new ReviewModeEngine();
 public DetectionReviewModeModule(DetectionCenterBus bus){super("DetectionReviewMode","review",bus);}
 public ReviewModeService getService(){return service;}
 public ReviewModeEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}