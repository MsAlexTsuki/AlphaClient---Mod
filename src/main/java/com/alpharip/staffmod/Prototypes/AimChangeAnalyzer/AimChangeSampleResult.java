package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Result of validating and storing one change observation. */
public final class AimChangeSampleResult {
 public enum Status { ACCEPTED, DISABLED, INVALID_SAMPLE, STORAGE_REJECTED }
 private final Status status; private final String message; private final AimChangeSample sample;
 private AimChangeSampleResult(Status status,String message,AimChangeSample sample){this.status=status;this.message=message;this.sample=sample;}
 public static AimChangeSampleResult of(Status status,String message,AimChangeSample sample){return new AimChangeSampleResult(status,message,sample);}
 public Status getStatus(){return status;} public String getMessage(){return message;} public AimChangeSample getSample(){return sample;}
 public boolean isAccepted(){return status==Status.ACCEPTED;}
}