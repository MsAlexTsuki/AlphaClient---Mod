package com.alpharip.staffmod.detectioncenter.investigationassistant;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionInvestigationAssistantModule extends DetectionCenterModule {
 private final DetectionInvestigationAssistantValidator validator=new DetectionInvestigationAssistantValidator();
 private final InvestigationAssistantService service=new InvestigationAssistantService();
 private final InvestigationAssistantEngine engine=new InvestigationAssistantEngine();
 public DetectionInvestigationAssistantModule(DetectionCenterBus bus){super("DetectionInvestigationAssistant","investigation",bus);}
 public InvestigationAssistantService getService(){return service;}
 public InvestigationAssistantEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}