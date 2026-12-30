package com.alpharip.staffmod.detectioncenter.eventaggregator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionEventAggregator service before they enter the shared event stream. */
public final class DetectionEventAggregatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionEventAggregator: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionEventAggregator: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionEventAggregator: timestamp must be non-negative.");
  return delegate.validate("DetectionEventAggregator",type,timestampMillis,payload);
 }
}