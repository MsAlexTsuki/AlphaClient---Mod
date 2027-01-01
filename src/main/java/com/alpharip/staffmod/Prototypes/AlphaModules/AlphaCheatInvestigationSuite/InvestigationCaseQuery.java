package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationCaseQuery {
 private final InvestigationCaseStatus status; private final String assignee,text;
 public InvestigationCaseQuery(InvestigationCaseStatus status,String assignee,String text){this.status=status;this.assignee=assignee;this.text=text;} public InvestigationCaseStatus getStatus(){return status;} public String getAssignee(){return assignee;} public String getText(){return text;}
}
