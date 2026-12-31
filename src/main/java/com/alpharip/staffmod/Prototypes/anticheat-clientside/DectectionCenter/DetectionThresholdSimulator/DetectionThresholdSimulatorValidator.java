package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionThresholdSimulator service before they enter the shared event stream. */
public final class DetectionThresholdSimulatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionThresholdSimulator: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionThresholdSimulator: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionThresholdSimulator: timestamp must be non-negative.");
  return delegate.validate("DetectionThresholdSimulator",type,timestampMillis,payload);
 }
}