package com.alpharip.staffmod.Prototypes.AppealEscalation;
public final class AppealEscalationFormatter {
 private AppealEscalationFormatter(){}
 public static String format(AppealEscalationEntry e){if(e==null)return "";return "Appeal "+e.getAppealId()+" | "+e.getStatus()+" | "+e.getPriority()+" | created by "+e.getCreatedBy()+" | reviewer "+(e.getAssignedReviewer().isEmpty()?"unassigned":e.getAssignedReviewer())+" | "+e.getReason();}
}
