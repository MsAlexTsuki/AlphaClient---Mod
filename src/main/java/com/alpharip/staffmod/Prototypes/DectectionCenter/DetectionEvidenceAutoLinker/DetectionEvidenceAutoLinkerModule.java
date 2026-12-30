package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionEvidenceAutoLinkerModule extends DetectionCenterModule {
 private final DetectionEvidenceAutoLinkerValidator validator=new DetectionEvidenceAutoLinkerValidator();
 private final EvidenceAutoLinkerService service=new EvidenceAutoLinkerService();
 private final EvidenceAutoLinkerEngine engine=new EvidenceAutoLinkerEngine();
 public DetectionEvidenceAutoLinkerModule(DetectionCenterBus bus){super("DetectionEvidenceAutoLinker","evidence",bus);}
 public EvidenceAutoLinkerService getService(){return service;}
 public EvidenceAutoLinkerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}