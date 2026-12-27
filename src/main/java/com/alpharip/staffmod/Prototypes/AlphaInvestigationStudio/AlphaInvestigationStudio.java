package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Local composition root for the investigation-management prototype. */
public final class AlphaInvestigationStudio {
 public static final String NAME="Alpha Investigation Studio",CATEGORY="StaffOps",STATUS="PROTOTYPE",REQUIRED_ACCESS="Unconfirmed";
 private final Map<String,Object> modules=new LinkedHashMap<String,Object>();
 private final InvestigationService investigations;
 private final InvestigationTimelineService timeline;
 private final InvestigationWorkflowService workflows;
 private final InvestigationEvidenceService evidence;
 private final InvestigationNotesService notes;
 private final InvestigationNotificationCenter notifications;
 private final InvestigationAssignmentService assignments;
 private final InvestigationDashboardService dashboard;
 public AlphaInvestigationStudio(){this(new InMemoryInvestigationRepository());}
 public AlphaInvestigationStudio(InvestigationRepository repository){
  investigations=new InvestigationService(repository);timeline=new InvestigationTimelineService();workflows=new InvestigationWorkflowService();evidence=new InvestigationEvidenceService();notes=new InvestigationNotesService();notifications=new InvestigationNotificationCenter();assignments=new InvestigationAssignmentService();dashboard=new InvestigationDashboardService(investigations);
  register("investigations",investigations);register("timeline",timeline);register("eventFilter",new InvestigationEventFilter());register("eventSearch",new InvestigationEventSearch());register("workflow",workflows);register("evidence",evidence);register("changeHistory",investigations);register("collaborationNotes",notes);register("notifications",notifications);register("assignments",assignments);register("dashboard",dashboard);register("caseSearch",new InvestigationCaseSearch());register("caseFilter",new InvestigationCaseFilter());
 }
 public synchronized void register(String key,Object module){if(key!=null&&!key.trim().isEmpty()&&module!=null)modules.put(key.trim(),module);}
 public synchronized Object getModule(String key){return modules.get(key);}
 public synchronized Map<String,Object> getModules(){return Collections.unmodifiableMap(new LinkedHashMap<String,Object>(modules));}
 public InvestigationService getInvestigations(){return investigations;} public InvestigationTimelineService getTimeline(){return timeline;} public InvestigationWorkflowService getWorkflows(){return workflows;} public InvestigationEvidenceService getEvidence(){return evidence;} public InvestigationNotesService getNotes(){return notes;} public InvestigationNotificationCenter getNotifications(){return notifications;} public InvestigationAssignmentService getAssignments(){return assignments;} public InvestigationDashboardService getDashboard(){return dashboard;}
}
