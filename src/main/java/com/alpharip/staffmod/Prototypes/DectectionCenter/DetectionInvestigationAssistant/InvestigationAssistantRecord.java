package com.alpharip.staffmod.detectioncenter.investigationassistant;
/** Immutable timestamped record produced by the DetectionInvestigationAssistant feature service. */
public final class InvestigationAssistantRecord {
 private final String id,kind,payload; private final long timestampMillis;
 public InvestigationAssistantRecord(String id,String kind,long timestampMillis,String payload){
  if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("id is required");
  if(kind==null||kind.trim().isEmpty())throw new IllegalArgumentException("kind is required");
  if(timestampMillis<0L)throw new IllegalArgumentException("timestampMillis must be non-negative");
  if(payload==null)throw new IllegalArgumentException("payload is required");
  this.id=id.trim();this.kind=kind.trim();this.timestampMillis=timestampMillis;this.payload=payload;
 }
 public String getId(){return id;} public String getKind(){return kind;} public long getTimestampMillis(){return timestampMillis;} public String getPayload(){return payload;}
}