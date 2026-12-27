package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentSettings {
 private boolean enabled=true; private int maxActiveAssignmentsPerStaff=10; private boolean allowMultiplePrimaryReviewers=false;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getMaxActiveAssignmentsPerStaff(){return maxActiveAssignmentsPerStaff;}
 public synchronized void setMaxActiveAssignmentsPerStaff(int v){if(v<1||v>100)throw new IllegalArgumentException("limit must be 1..100");maxActiveAssignmentsPerStaff=v;}
 public synchronized boolean isAllowMultiplePrimaryReviewers(){return allowMultiplePrimaryReviewers;} public synchronized void setAllowMultiplePrimaryReviewers(boolean v){allowMultiplePrimaryReviewers=v;}
}
