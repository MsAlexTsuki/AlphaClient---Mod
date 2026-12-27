package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentQuery {
 private final String appealId,staffId; private final AppealAssignmentRole role; private final AppealAssignmentStatus status;
 public AppealAssignmentQuery(String appealId,String staffId,AppealAssignmentRole role,AppealAssignmentStatus status){this.appealId=appealId;this.staffId=staffId;this.role=role;this.status=status;}
 public String getAppealId(){return appealId;} public String getStaffId(){return staffId;} public AppealAssignmentRole getRole(){return role;} public AppealAssignmentStatus getStatus(){return status;}
}
