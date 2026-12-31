package com.alpharip.staffmod.detectioncenter.importer;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionImporter service before they enter the shared event stream. */
public final class DetectionImporterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionImporter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionImporter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionImporter: timestamp must be non-negative.");
  return delegate.validate("DetectionImporter",type,timestampMillis,payload);
 }
}