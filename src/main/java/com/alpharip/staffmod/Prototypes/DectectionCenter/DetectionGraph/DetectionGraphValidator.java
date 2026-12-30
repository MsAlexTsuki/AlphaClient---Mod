package com.alpharip.staffmod.detectioncenter.graph;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionGraph service before they enter the shared event stream. */
public final class DetectionGraphValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionGraph: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionGraph: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionGraph: timestamp must be non-negative.");
  return delegate.validate("DetectionGraph",type,timestampMillis,payload);
 }
}