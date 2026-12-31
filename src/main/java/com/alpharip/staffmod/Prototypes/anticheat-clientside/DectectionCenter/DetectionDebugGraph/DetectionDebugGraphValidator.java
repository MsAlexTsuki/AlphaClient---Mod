package com.alpharip.staffmod.detectioncenter.debuggraph;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionDebugGraph service before they enter the shared event stream. */
public final class DetectionDebugGraphValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionDebugGraph: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionDebugGraph: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionDebugGraph: timestamp must be non-negative.");
  return delegate.validate("DetectionDebugGraph",type,timestampMillis,payload);
 }
}