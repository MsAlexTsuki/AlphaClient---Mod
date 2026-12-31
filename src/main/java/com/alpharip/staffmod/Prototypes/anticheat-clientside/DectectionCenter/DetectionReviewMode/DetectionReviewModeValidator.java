package com.alpharip.staffmod.detectioncenter.reviewmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionReviewMode service before they enter the shared event stream. */
public final class DetectionReviewModeValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionReviewMode: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionReviewMode: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionReviewMode: timestamp must be non-negative.");
  return delegate.validate("DetectionReviewMode",type,timestampMillis,payload);
 }
}