package com.alpharip.staffmod.detectioncenter.ruleexporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleExporter service before they enter the shared event stream. */
public final class DetectionRuleExporterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleExporter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleExporter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleExporter: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleExporter",type,timestampMillis,payload);
 }
}