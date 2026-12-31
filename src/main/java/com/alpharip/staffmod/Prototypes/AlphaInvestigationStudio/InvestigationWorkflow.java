package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class InvestigationWorkflow {
 private final String investigationId;private final List<InvestigationWorkflowStep> steps;
 public InvestigationWorkflow(String id,List<InvestigationWorkflowStep> steps){investigationId=InvestigationValidator.required(id,"investigationId");this.steps=Collections.unmodifiableList(new ArrayList<InvestigationWorkflowStep>(steps==null?Collections.<InvestigationWorkflowStep>emptyList():steps));}
 public String getInvestigationId(){return investigationId;}public List<InvestigationWorkflowStep> getSteps(){return steps;}
}
