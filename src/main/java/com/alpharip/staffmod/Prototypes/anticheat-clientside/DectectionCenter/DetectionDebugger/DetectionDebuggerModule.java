package com.alpharip.staffmod.detectioncenter.debugger;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionDebuggerModule extends DetectionCenterModule {
 private final DetectionDebuggerValidator validator=new DetectionDebuggerValidator();
 private final DebuggerService service=new DebuggerService();
 private final DebuggerEngine engine=new DebuggerEngine();
 public DetectionDebuggerModule(DetectionCenterBus bus){super("DetectionDebugger","debugging",bus);}
 public DebuggerService getService(){return service;}
 public DebuggerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}