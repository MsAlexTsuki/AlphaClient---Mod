package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalValidator {
 public String validate(AppealReversalRecord r){
 if(r==null)return "Record is required.";if(blank(r.getRecordId()))return "Record ID is required.";
 if(blank(r.getAppealId()))return "Appeal ID is required.";if(r.getDecidedAtMillis()<=0)return "Decision timestamp must be positive.";
 if(blank(r.getCategory()))return "Category is required.";if(blank(r.getReviewerId()))return "Reviewer ID is required.";
 if(r.getNote()!=null&&r.getNote().length()>1000)return "Note exceeds 1000 characters.";return null;}
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
}