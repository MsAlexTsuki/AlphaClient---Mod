package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.*;
/** Compatibility facade retaining the original string-record and enabled-state methods. */
public final class AppealEscalationLog {
 private final List<String> records=new ArrayList<String>();private final AppealEscalationService service;private final AppealEscalationSearchService search;
 public AppealEscalationLog(){AppealEscalationSettings s=new AppealEscalationSettings();AppealEscalationRepository r=new InMemoryAppealEscalationRepository();service=new AppealEscalationService(r,null,new AppealEscalationValidator(),s,new AppealEscalationClock());search=new AppealEscalationSearchService(r,s);}
 public AppealEscalationLog(AppealEscalationService service,AppealEscalationSearchService search){if(service==null||search==null)throw new IllegalArgumentException("Services required");this.service=service;this.search=search;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized boolean isEnabled(){return service.settings().isEnabled();}public synchronized void setEnabled(boolean enabled){service.settings().setEnabled(enabled);}
 /** Clears only legacy text records; escalation audit history is retained. */
 public synchronized void clear(){records.clear();}
 public AppealEscalationService getService(){return service;}
 public List<AppealEscalationEntry> search(String actorId,AppealEscalationQuery query){return service.search(actorId,query);}
 public AppealEscalationHistory history(String actorId,String escalationId){return service.history(actorId,escalationId);}
}
