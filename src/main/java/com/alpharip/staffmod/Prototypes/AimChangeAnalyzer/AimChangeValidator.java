package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Validation for scalar aim-change samples. */
public final class AimChangeValidator {
 private AimChangeValidator(){}
 public static String validate(AimChangeSample s){
  if(s==null)return "Sample is required";
  if(s.getSourceId()==null||s.getSourceId().trim().isEmpty())return "Source ID is required";
  if(s.getSourceId().length()>128)return "Source ID exceeds 128 characters";
  if(s.getTimestampMillis()<0L)return "Timestamp cannot be negative";
  if(Double.isNaN(s.getValue())||Double.isInfinite(s.getValue()))return "Value must be finite";
  return null;
 }
}