package com.alpharip.staffmod.detectioncenter.core;
public final class DetectionCenterEvent {
 private final String id,moduleId,type,payload; private final long timestampMillis;
 public DetectionCenterEvent(String id,String moduleId,String type,long timestampMillis,String payload){this.id=id;this.moduleId=moduleId;this.type=type;this.timestampMillis=timestampMillis;this.payload=payload;}
 public String getId(){return id;} public String getModuleId(){return moduleId;} public String getType(){return type;} public long getTimestampMillis(){return timestampMillis;} public String getPayload(){return payload;}
}