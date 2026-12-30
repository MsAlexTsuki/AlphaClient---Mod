package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEvidenceAutoLinker to the shared Detection Center event bus. */
public final class DetectionEvidenceAutoLinkerModule extends DetectionCenterModule {
 private final DetectionEvidenceAutoLinkerValidator validator=new DetectionEvidenceAutoLinkerValidator();
 public DetectionEvidenceAutoLinkerModule(DetectionCenterBus bus){super("DetectionEvidenceAutoLinker","evidence",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}