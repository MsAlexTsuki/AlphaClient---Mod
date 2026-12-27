package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentValidator {
 public String validate(AppealAssignmentRequest r){
  if(r==null)return "Assignment request is missing";
  if(blank(r.getAppealId()))return "Appeal ID is required";
  if(blank(r.getStaffId()))return "Staff ID is required";
  if(blank(r.getActorId()))return "Assigning staff ID is required";
  if(r.getRole()==null)return "Assignment role is required";
  if(r.getNotes()!=null&&r.getNotes().length()>500)return "Notes cannot exceed 500 characters";
  return null;
 }
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
}
