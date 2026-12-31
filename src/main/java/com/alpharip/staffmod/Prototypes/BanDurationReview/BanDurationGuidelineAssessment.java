package com.alpharip.staffmod.Prototypes.BanDurationReview;
/** Descriptive comparison against an optional, manually supplied guideline. */
public final class BanDurationGuidelineAssessment {
 public enum Status { NO_GUIDELINE, WITHIN_GUIDELINE, OUTSIDE_GUIDELINE }
 private final Status status;private final BanDurationGuideline guideline;private final BanDuration requested;
 public BanDurationGuidelineAssessment(Status status,BanDurationGuideline guideline,BanDuration requested){this.status=status;this.guideline=guideline;this.requested=requested;}
 public Status getStatus(){return status;}public BanDurationGuideline getGuideline(){return guideline;}public BanDuration getRequested(){return requested;}
}
