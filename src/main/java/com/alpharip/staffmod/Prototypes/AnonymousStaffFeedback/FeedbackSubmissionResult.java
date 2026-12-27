package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class FeedbackSubmissionResult {
 public enum Status { ACCEPTED, DISABLED, INVALID, STORAGE_ERROR }
 private final Status status; private final String feedbackId, message;
 private FeedbackSubmissionResult(Status status,String id,String message){this.status=status;feedbackId=id;this.message=message;}
 public static FeedbackSubmissionResult of(Status s,String id,String message){return new FeedbackSubmissionResult(s,id,message);}
 public Status getStatus(){return status;} public String getFeedbackId(){return feedbackId;} public String getMessage(){return message;}
}
