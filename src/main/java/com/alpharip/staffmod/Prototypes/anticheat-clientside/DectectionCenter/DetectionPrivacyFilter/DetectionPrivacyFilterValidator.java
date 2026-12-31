package com.alpharip.staffmod.detectioncenter.privacyfilter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionPrivacyFilter service before they enter the shared event stream. */
public final class DetectionPrivacyFilterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionPrivacyFilter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionPrivacyFilter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionPrivacyFilter: timestamp must be non-negative.");
  return delegate.validate("DetectionPrivacyFilter",type,timestampMillis,payload);
 }
}