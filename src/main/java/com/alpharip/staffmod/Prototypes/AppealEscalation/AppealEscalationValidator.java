package com.alpharip.staffmod.Prototypes.AppealEscalation;
public final class AppealEscalationValidator {
 public String validate(AppealEscalationRequest r,AppealEscalationSettings s){
  if(r==null)return "Request is required";if(blank(r.getAppealId()))return "Appeal ID is required";
  if(blank(r.getReason()))return "Escalation reason is required";if(blank(r.getActorId()))return "Actor ID is required";
  if(r.getPriority()==null)return "Priority is required";if(r.getReason().trim().length()>s.getMaxReasonLength())return "Reason exceeds configured limit";
  if(r.getTargetReviewer()!=null&&r.getTargetReviewer().trim().length()>64)return "Reviewer ID is too long";return null;
 }
 public String validateNote(String note,AppealEscalationSettings s){if(blank(note))return "Note is required";return note.trim().length()>s.getMaxNoteLength()?"Note exceeds configured limit":null;}
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
}
