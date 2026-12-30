package com.alpharip.staffmod.detectioncenter.eventaggregator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionEventAggregator. */
public final class DetectionEventAggregatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionEventAggregator",type,timestampMillis,payload);}
}