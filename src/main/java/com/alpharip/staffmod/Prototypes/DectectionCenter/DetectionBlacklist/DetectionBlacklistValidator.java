package com.alpharip.staffmod.detectioncenter.blacklist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionBlacklist service before they enter the shared event stream. */
public final class DetectionBlacklistValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionBlacklist: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionBlacklist: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionBlacklist: timestamp must be non-negative.");
  return delegate.validate("DetectionBlacklist",type,timestampMillis,payload);
 }
}