package com.alpharip.staffmod.detectioncenter.exporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionExporterModule extends DetectionCenterModule {
 private final DetectionExporterValidator validator=new DetectionExporterValidator();
 private final ExporterService service=new ExporterService();
 private final ExporterEngine engine=new ExporterEngine();
 public DetectionExporterModule(DetectionCenterBus bus){super("DetectionExporter","data-transfer",bus);}
 public ExporterService getService(){return service;}
 public ExporterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}