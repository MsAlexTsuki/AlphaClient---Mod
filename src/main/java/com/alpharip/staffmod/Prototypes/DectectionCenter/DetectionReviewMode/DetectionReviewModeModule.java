package com.alpharip.staffmod.detectioncenter.reviewmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionReviewMode to the shared Detection Center event bus. */
public final class DetectionReviewModeModule extends DetectionCenterModule {
 private final DetectionReviewModeValidator validator=new DetectionReviewModeValidator();
 public DetectionReviewModeModule(DetectionCenterBus bus){super("DetectionReviewMode","review",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}