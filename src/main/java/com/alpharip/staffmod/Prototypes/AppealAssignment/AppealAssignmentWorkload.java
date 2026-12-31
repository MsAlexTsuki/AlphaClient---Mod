package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentWorkload {
 private final String staffId; private final int activeCount,limit;
 public AppealAssignmentWorkload(String staffId,int activeCount,int limit){this.staffId=staffId;this.activeCount=activeCount;this.limit=limit;}
 public String getStaffId(){return staffId;} public int getActiveCount(){return activeCount;} public int getLimit(){return limit;} public boolean isAtCapacity(){return activeCount>=limit;}
}
