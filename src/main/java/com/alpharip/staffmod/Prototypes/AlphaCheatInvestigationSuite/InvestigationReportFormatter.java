package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationReportFormatter {
 public String format(InvestigationCase c){if(c==null)return "Case not found.";return "Case: "+c.getReference()+"\nTitle: "+c.getTitle()+"\nStatus: "+c.getStatus()+"\nAssignee: "+(c.getAssignee()==null?"Unassigned":c.getAssignee())+"\nCreated: "+c.getCreatedAt()+"\nUpdated: "+c.getUpdatedAt()+"\nDescription: "+c.getDescription();}
}
