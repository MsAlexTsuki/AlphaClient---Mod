package com.alpharip.staffmod.detectioncenter.exporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionExporter service before they enter the shared event stream. */
public final class DetectionExporterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionExporter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionExporter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionExporter: timestamp must be non-negative.");
  return delegate.validate("DetectionExporter",type,timestampMillis,payload);
 }
}