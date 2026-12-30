package com.alpharip.staffmod.detectioncenter.privacyfilter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionPrivacyFilter. */
public final class DetectionPrivacyFilterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionPrivacyFilter",type,timestampMillis,payload);}
}