package com.alpharip.staffmod.prototypes.rootcausereview;

public final class IncidentPostMortemSummary {
    private final String incidentId,title,description,directCause,impact,correctiveAction,preventionPlan;
    private final IncidentSeverity severity; private final IncidentRootCause rootCause; private final IncidentStatus status;
    IncidentPostMortemSummary(IncidentRecord r){incidentId=r.getId();title=r.getTitle();description=r.getDescription();directCause=r.getDirectCause();impact=r.getImpact();correctiveAction=r.getCorrectiveAction();preventionPlan=r.getPreventionPlan();severity=r.getSeverity();rootCause=r.getRootCause();status=r.getStatus();}
    public String getIncidentId(){return incidentId;} public String getTitle(){return title;} public String getDescription(){return description;} public String getDirectCause(){return directCause;} public String getImpact(){return impact;} public String getCorrectiveAction(){return correctiveAction;} public String getPreventionPlan(){return preventionPlan;} public IncidentSeverity getSeverity(){return severity;} public IncidentRootCause getRootCause(){return rootCause;} public IncidentStatus getStatus(){return status;}
}
