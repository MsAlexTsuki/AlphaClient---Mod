package com.alpharip.staffmod.detectioncenter.debugconsole;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionDebugConsole to the shared Detection Center event bus. */
public final class DetectionDebugConsoleModule extends DetectionCenterModule {
 private final DetectionDebugConsoleValidator validator=new DetectionDebugConsoleValidator();
 public DetectionDebugConsoleModule(DetectionCenterBus bus){super("DetectionDebugConsole","debugging",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}