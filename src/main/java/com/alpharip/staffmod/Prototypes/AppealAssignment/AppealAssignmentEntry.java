package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.time.Instant;
public final class AppealAssignmentEntry {
 private final String assignmentId,appealId,staffId,assignedBy,notes;
 private final AppealAssignmentStatus status;
 private final AppealAssignmentRole role;
 private final Instant assignedAt,updatedAt;
 public AppealAssignmentEntry(String assignmentId,String appealId,String staffId,String assignedBy,AppealAssignmentRole role,AppealAssignmentStatus status,Instant assignedAt,Instant updatedAt,String notes){
  if(blank(assignmentId)||blank(appealId)||blank(staffId)||blank(assignedBy)||role==null||status==null||assignedAt==null||updatedAt==null)throw new IllegalArgumentException("Required assignment fields missing");
  this.assignmentId=assignmentId;this.appealId=appealId;this.staffId=staffId;this.assignedBy=assignedBy;this.role=role;this.status=status;this.assignedAt=assignedAt;this.updatedAt=updatedAt;this.notes=notes;
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
 public String getAssignmentId(){return assignmentId;} public String getAppealId(){return appealId;} public String getStaffId(){return staffId;} public String getAssignedBy(){return assignedBy;}
 public AppealAssignmentRole getRole(){return role;} public AppealAssignmentStatus getStatus(){return status;} public Instant getAssignedAt(){return assignedAt;} public Instant getUpdatedAt(){return updatedAt;} public String getNotes(){return notes;}
 public AppealAssignmentEntry withStatus(AppealAssignmentStatus s,Instant at){return new AppealAssignmentEntry(assignmentId,appealId,staffId,assignedBy,role,s,assignedAt,at,notes);}
}
