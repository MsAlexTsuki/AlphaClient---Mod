package com.alpharip.staffmod.detectioncenter.debugger;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionDebugger to the shared Detection Center event bus. */
public final class DetectionDebuggerModule extends DetectionCenterModule {
 private final DetectionDebuggerValidator validator=new DetectionDebuggerValidator();
 public DetectionDebuggerModule(DetectionCenterBus bus){super("DetectionDebugger","debugging",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}