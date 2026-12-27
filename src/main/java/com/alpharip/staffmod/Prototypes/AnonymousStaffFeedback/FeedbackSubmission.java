package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class FeedbackSubmission {
 private final String message; private final FeedbackCategory category;
 public FeedbackSubmission(String message,FeedbackCategory category){this.message=message;this.category=category;}
 public String getMessage(){return message;} public FeedbackCategory getCategory(){return category;}
}
