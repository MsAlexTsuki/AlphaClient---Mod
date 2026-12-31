package com.alpharip.staffmod.detectioncenter.core;
import java.util.concurrent.atomic.AtomicLong;
public abstract class DetectionCenterModule {
 private final DetectionCenterDescriptor descriptor; private final DetectionCenterBus bus; private final AtomicLong sequence=new AtomicLong();
 private final DetectionCenterValidator validator=new DetectionCenterValidator(); private final DetectionCenterPrivacyFilter privacy=new DetectionCenterPrivacyFilter();
 protected DetectionCenterModule(String id,String category,DetectionCenterBus bus){if(bus==null)throw new IllegalArgumentException("bus is required");descriptor=new DetectionCenterDescriptor(id,category);this.bus=bus;}
 public DetectionCenterDescriptor getDescriptor(){return descriptor;}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validator.validate(descriptor.getId(),type,timestampMillis,payload);if(!result.isValid())return result;
  DetectionCenterEvent event=new DetectionCenterEvent(descriptor.getId()+":"+sequence.incrementAndGet(),descriptor.getId(),type.trim(),timestampMillis,privacy.filter(payload));bus.publish(event);return result;
 }
}