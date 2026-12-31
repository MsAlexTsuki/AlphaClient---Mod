package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationValidationIssue {
 private final String code,message;private final int sampleIndex;
 public RotationValidationIssue(String code,String message,int sampleIndex){this.code=code;this.message=message;this.sampleIndex=sampleIndex;}
 public String getCode(){return code;}public String getMessage(){return message;}public int getSampleIndex(){return sampleIndex;}
}