package com.alpharip.staffmod.detectioncenter.profiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionProfiles service before they enter the shared event stream. */
public final class DetectionProfilesValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionProfiles: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionProfiles: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionProfiles: timestamp must be non-negative.");
  return delegate.validate("DetectionProfiles",type,timestampMillis,payload);
 }
}