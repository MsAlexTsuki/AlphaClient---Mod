package com.alpharip.staffmod.detectioncenter.trainingmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionTrainingMode service before they enter the shared event stream. */
public final class DetectionTrainingModeValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionTrainingMode: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionTrainingMode: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionTrainingMode: timestamp must be non-negative.");
  return delegate.validate("DetectionTrainingMode",type,timestampMillis,payload);
 }
}