package com.alpharip.staffmod.detectioncenter.importer;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionImporterModule extends DetectionCenterModule {
 private final DetectionImporterValidator validator=new DetectionImporterValidator();
 private final ImporterService service=new ImporterService();
 private final ImporterEngine engine=new ImporterEngine();
 public DetectionImporterModule(DetectionCenterBus bus){super("DetectionImporter","data-transfer",bus);}
 public ImporterService getService(){return service;}
 public ImporterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}