package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class AnonymousFeedbackValidator {
 public static final int MAX_LENGTH=2000;
 public String validate(FeedbackSubmission submission){
  if(submission==null)return "Feedback submission is missing";
  if(submission.getCategory()==null)return "Select a feedback category";
  String message=submission.getMessage();
  if(message==null||message.trim().isEmpty())return "Feedback message cannot be empty";
  if(message.trim().length()>MAX_LENGTH)return "Feedback exceeds the 2000 character limit";
  return null;
 }
}
