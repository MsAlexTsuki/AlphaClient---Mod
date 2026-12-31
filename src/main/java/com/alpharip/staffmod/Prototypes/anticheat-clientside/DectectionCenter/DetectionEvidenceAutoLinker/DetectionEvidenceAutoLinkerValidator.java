package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionEvidenceAutoLinker service before they enter the shared event stream. */
public final class DetectionEvidenceAutoLinkerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionEvidenceAutoLinker: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionEvidenceAutoLinker: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionEvidenceAutoLinker: timestamp must be non-negative.");
  return delegate.validate("DetectionEvidenceAutoLinker",type,timestampMillis,payload);
 }
}