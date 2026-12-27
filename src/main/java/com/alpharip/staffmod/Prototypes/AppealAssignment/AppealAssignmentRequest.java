package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentRequest {
 private final String appealId,staffId,actorId,notes; private final AppealAssignmentRole role;
 public AppealAssignmentRequest(String appealId,String staffId,String actorId,AppealAssignmentRole role,String notes){this.appealId=appealId;this.staffId=staffId;this.actorId=actorId;this.role=role;this.notes=notes;}
 public String getAppealId(){return appealId;} public String getStaffId(){return staffId;} public String getActorId(){return actorId;} public AppealAssignmentRole getRole(){return role;} public String getNotes(){return notes;}
}
