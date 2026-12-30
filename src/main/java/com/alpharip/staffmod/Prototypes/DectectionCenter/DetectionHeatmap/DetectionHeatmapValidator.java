package com.alpharip.staffmod.detectioncenter.heatmap;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionHeatmap service before they enter the shared event stream. */
public final class DetectionHeatmapValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionHeatmap: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionHeatmap: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionHeatmap: timestamp must be non-negative.");
  return delegate.validate("DetectionHeatmap",type,timestampMillis,payload);
 }
}