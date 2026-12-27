package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationValidator {
 public String validate(double value,long timestamp,String source){
  if(Double.isNaN(value)||Double.isInfinite(value))return "Acceleration value must be finite";
  if(timestamp<=0)return "Timestamp must be positive";if(source!=null&&source.trim().length()>128)return "Source identifier is too long";return null;
 }
}
