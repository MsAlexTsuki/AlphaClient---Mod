package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionEventDeduplicator service before they enter the shared event stream. */
public final class DetectionEventDeduplicatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionEventDeduplicator: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionEventDeduplicator: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionEventDeduplicator: timestamp must be non-negative.");
  return delegate.validate("DetectionEventDeduplicator",type,timestampMillis,payload);
 }
}