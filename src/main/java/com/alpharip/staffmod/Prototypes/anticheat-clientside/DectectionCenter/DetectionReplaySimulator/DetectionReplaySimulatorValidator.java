package com.alpharip.staffmod.detectioncenter.replaysimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionReplaySimulator service before they enter the shared event stream. */
public final class DetectionReplaySimulatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionReplaySimulator: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionReplaySimulator: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionReplaySimulator: timestamp must be non-negative.");
  return delegate.validate("DetectionReplaySimulator",type,timestampMillis,payload);
 }
}