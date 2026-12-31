package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Validates velocity samples before storage. */
public final class AimVelocityValidator {
 private AimVelocityValidator(){}
 public static String validate(AimVelocitySample s){
  if(s==null)return "Sample is required";
  if(s.getSourceId()==null||s.getSourceId().trim().isEmpty())return "Source ID is required";
  if(s.getSourceId().length()>128)return "Source ID exceeds 128 characters";
  if(s.getTimestampMillis()<0)return "Timestamp cannot be negative";
  if(Double.isNaN(s.getVelocity())||Double.isInfinite(s.getVelocity()))return "Velocity must be finite";
  return null;
 }
}