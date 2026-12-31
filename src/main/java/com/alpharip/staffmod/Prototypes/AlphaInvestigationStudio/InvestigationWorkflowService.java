package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class InvestigationWorkflowService {
 private final Map<String,List<InvestigationWorkflowStep>> workflows=new LinkedHashMap<String,List<InvestigationWorkflowStep>>();
 public synchronized void addStep(String caseId,InvestigationWorkflowStep step){String id=InvestigationValidator.required(caseId,"investigationId");if(step==null)throw new IllegalArgumentException("step required");List<InvestigationWorkflowStep> list=workflows.get(id);if(list==null){list=new ArrayList<InvestigationWorkflowStep>();workflows.put(id,list);}for(InvestigationWorkflowStep old:list)if(old.getId().equals(step.getId()))throw new IllegalArgumentException("duplicate workflow step");list.add(step);}
 public synchronized boolean removeStep(String caseId,String stepId){List<InvestigationWorkflowStep> list=workflows.get(caseId);if(list==null)return false;for(int i=0;i<list.size();i++)if(list.get(i).getId().equals(stepId)){list.remove(i);return true;}return false;}
 public synchronized InvestigationWorkflow build(String caseId){List<InvestigationWorkflowStep> list=workflows.get(caseId);return new InvestigationWorkflow(caseId,list==null?null:list);}
}
