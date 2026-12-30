package com.alpharip.staffmod.detectioncenter.debugtimeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionDebugTimeline. */
public final class DetectionDebugTimelineValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionDebugTimeline",type,timestampMillis,payload);}
}