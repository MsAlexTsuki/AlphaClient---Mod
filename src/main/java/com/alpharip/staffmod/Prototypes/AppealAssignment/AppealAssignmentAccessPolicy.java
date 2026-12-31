package com.alpharip.staffmod.Prototypes.AppealAssignment;

public interface AppealAssignmentAccessPolicy {
 boolean canAssign(String actorId,String appealId,String targetStaffId);
 boolean canView(String actorId,String appealId);
 boolean canManage(String actorId,String appealId);
}
