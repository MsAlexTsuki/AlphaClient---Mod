package com.alpharip.staffmod.detectioncenter.ruletester;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleTester service before they enter the shared event stream. */
public final class DetectionRuleTesterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleTester: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleTester: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleTester: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleTester",type,timestampMillis,payload);
 }
}