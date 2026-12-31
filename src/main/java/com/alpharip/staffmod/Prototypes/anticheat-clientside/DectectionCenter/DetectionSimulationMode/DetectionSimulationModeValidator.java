package com.alpharip.staffmod.detectioncenter.simulationmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionSimulationMode service before they enter the shared event stream. */
public final class DetectionSimulationModeValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionSimulationMode: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionSimulationMode: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionSimulationMode: timestamp must be non-negative.");
  return delegate.validate("DetectionSimulationMode",type,timestampMillis,payload);
 }
}