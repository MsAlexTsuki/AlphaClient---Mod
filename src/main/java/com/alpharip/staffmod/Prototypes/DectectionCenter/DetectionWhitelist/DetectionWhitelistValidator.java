package com.alpharip.staffmod.detectioncenter.whitelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionWhitelist. */
public final class DetectionWhitelistValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionWhitelist",type,timestampMillis,payload);}
}