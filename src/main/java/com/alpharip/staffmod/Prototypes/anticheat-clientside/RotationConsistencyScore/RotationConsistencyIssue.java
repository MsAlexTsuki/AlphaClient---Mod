package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
public final class RotationConsistencyIssue {
 private final String code,message;private final int sampleIndex;
 public RotationConsistencyIssue(String code,String message,int sampleIndex){this.code=code;this.message=message;this.sampleIndex=sampleIndex;}
 public String getCode(){return code;}public String getMessage(){return message;}public int getSampleIndex(){return sampleIndex;}
}