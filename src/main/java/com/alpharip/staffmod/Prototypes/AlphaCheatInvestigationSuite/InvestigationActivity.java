package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationActivity {
 private final String caseId,actor,action,details; private final long timestamp;
 public InvestigationActivity(String caseId,String actor,String action,String details,long timestamp){this.caseId=caseId;this.actor=actor;this.action=action;this.details=details;this.timestamp=timestamp;} public String getCaseId(){return caseId;} public String getActor(){return actor;} public String getAction(){return action;} public String getDetails(){return details;} public long getTimestamp(){return timestamp;}
}
