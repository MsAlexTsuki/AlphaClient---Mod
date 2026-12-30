package com.alpharip.staffmod.aimsequenceanalyzer;
/** Typed observation-ingestion outcome. */
public final class AimSequenceSampleResult {
 public enum Status{ACCEPTED,DISABLED,INVALID,STORAGE_REJECTED}
 private final Status status; private final AimSequencePoint point; private final String message;
 public AimSequenceSampleResult(Status status,AimSequencePoint point,String message){if(status==null)throw new IllegalArgumentException("Status required");this.status=status;this.point=point;this.message=message==null?"":message;}
 public Status getStatus(){return status;} public AimSequencePoint getPoint(){return point;} public String getMessage(){return message;} public boolean isAccepted(){return status==Status.ACCEPTED;}
}