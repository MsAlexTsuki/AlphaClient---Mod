package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionEvidenceAutoLinker. */
public final class DetectionEvidenceAutoLinkerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionEvidenceAutoLinker",type,timestampMillis,payload);}
}