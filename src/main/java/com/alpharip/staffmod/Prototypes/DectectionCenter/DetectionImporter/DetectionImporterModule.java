package com.alpharip.staffmod.detectioncenter.importer;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionImporter to the shared Detection Center event bus. */
public final class DetectionImporterModule extends DetectionCenterModule {
 private final DetectionImporterValidator validator=new DetectionImporterValidator();
 public DetectionImporterModule(DetectionCenterBus bus){super("DetectionImporter","data-transfer",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}