package com.alpharip.staffmod.detectioncenter.debugconsole;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionDebugConsoleModule extends DetectionCenterModule {
 private final DetectionDebugConsoleValidator validator=new DetectionDebugConsoleValidator();
 private final DebugConsoleService service=new DebugConsoleService();
 private final DebugConsoleEngine engine=new DebugConsoleEngine();
 public DetectionDebugConsoleModule(DetectionCenterBus bus){super("DetectionDebugConsole","debugging",bus);}
 public DebugConsoleService getService(){return service;}
 public DebugConsoleEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}