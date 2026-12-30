package com.alpharip.staffmod.detectioncenter.ignorelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionIgnoreList service before they enter the shared event stream. */
public final class DetectionIgnoreListValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionIgnoreList: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionIgnoreList: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionIgnoreList: timestamp must be non-negative.");
  return delegate.validate("DetectionIgnoreList",type,timestampMillis,payload);
 }
}