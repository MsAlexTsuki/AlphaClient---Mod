package com.alpharip.staffmod.detectioncenter.investigationassistant;
/** Feature-specific domain algorithms for DetectionInvestigationAssistant: investigation checklist completion ratio. */
public final class InvestigationAssistantEngine {
 public double completionRatio(java.util.List<String> steps,java.util.Set<String> completed){
 if(steps==null||steps.isEmpty())return 0D;int done=0;for(String step:steps)if(step!=null&&completed!=null&&completed.contains(step))done++;return (double)done/steps.size();
}
}