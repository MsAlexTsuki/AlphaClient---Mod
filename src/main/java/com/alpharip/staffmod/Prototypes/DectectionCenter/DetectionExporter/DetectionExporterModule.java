package com.alpharip.staffmod.detectioncenter.exporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionExporter to the shared Detection Center event bus. */
public final class DetectionExporterModule extends DetectionCenterModule {
 private final DetectionExporterValidator validator=new DetectionExporterValidator();
 public DetectionExporterModule(DetectionCenterBus bus){super("DetectionExporter","data-transfer",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}