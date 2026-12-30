package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Typed result of validating and storing one velocity sample. */
public final class AimVelocitySampleResult {
 public enum Status { ACCEPTED, DISABLED, INVALID_SAMPLE, STORAGE_REJECTED }
 private final Status status; private final String message; private final AimVelocitySample sample;
 private AimVelocitySampleResult(Status s,String m,AimVelocitySample a){status=s;message=m;sample=a;}
 public static AimVelocitySampleResult of(Status s,String m,AimVelocitySample a){return new AimVelocitySampleResult(s,m,a);}
 public Status getStatus(){return status;} public String getMessage(){return message;} public AimVelocitySample getSample(){return sample;}
 public boolean isAccepted(){return status==Status.ACCEPTED;}
}