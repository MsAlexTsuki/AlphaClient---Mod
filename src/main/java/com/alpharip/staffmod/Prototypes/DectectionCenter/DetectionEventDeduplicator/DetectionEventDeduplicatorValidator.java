package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionEventDeduplicator. */
public final class DetectionEventDeduplicatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionEventDeduplicator",type,timestampMillis,payload);}
}