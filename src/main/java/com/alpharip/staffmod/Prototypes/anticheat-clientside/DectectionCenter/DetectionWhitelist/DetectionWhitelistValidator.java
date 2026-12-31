package com.alpharip.staffmod.detectioncenter.whitelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionWhitelist service before they enter the shared event stream. */
public final class DetectionWhitelistValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionWhitelist: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionWhitelist: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionWhitelist: timestamp must be non-negative.");
  return delegate.validate("DetectionWhitelist",type,timestampMillis,payload);
 }
}