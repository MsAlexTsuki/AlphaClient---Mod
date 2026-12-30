package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.List;
/** Coordinates validation, descriptive analysis, local storage, history and reports. */
public final class ClickConsistencyService {
 private final ClickConsistencySettings settings;private final ClickConsistencyValidator validator=new ClickConsistencyValidator();private final ClickConsistencyAnalyzerEngine engine=new ClickConsistencyAnalyzerEngine();
 private final ClickConsistencyRepository repository;private final ClickConsistencyHistory history;private final ClickConsistencyEventLog events;
 public ClickConsistencyService(ClickConsistencySettings settings,ClickConsistencyRepository repository,ClickConsistencyHistory history){
  this.settings=settings==null?ClickConsistencySettings.defaults():settings;this.repository=repository==null?new InMemoryClickConsistencyRepository():repository;
  this.history=history==null?new InMemoryClickConsistencyHistory(this.settings.getHistoryLimit()):history;events=new ClickConsistencyEventLog(this.settings.getHistoryLimit());
 }
 public ClickConsistencyResult analyze(ClickConsistencySession session,long analyzedAtMillis){
  ClickConsistencyValidationResult v=validator.validate(session,settings);
  if(!v.isValid()){String m=v.getIssues().isEmpty()?"Invalid session":v.getIssues().get(0).getMessage();events.add(new ClickConsistencyEvent(ClickConsistencyEventType.ANALYSIS_REJECTED,session==null?"":session.getId(),m,analyzedAtMillis));return new ClickConsistencyResult(ClickConsistencyResultCode.INVALID_SESSION,m,null);}
  ClickConsistencyAnalysis a=engine.analyze(session,settings);history.add(new ClickConsistencyHistoryEntry(a,analyzedAtMillis));events.add(new ClickConsistencyEvent(ClickConsistencyEventType.ANALYSIS_ACCEPTED,session.getId(),"Analysis completed.",analyzedAtMillis));return new ClickConsistencyResult(ClickConsistencyResultCode.ACCEPTED,"Analysis completed.",a);
 }
 public boolean saveSession(ClickConsistencySession s){return validator.validate(s,settings).isValid()&&repository.save(s);}
 public ClickConsistencySession findSession(String id){return repository.find(id);}
 public List<ClickConsistencySession>listSessions(ClickConsistencyQuery q){return new ClickConsistencyFilter().apply(repository.list(),q);}
 public boolean removeSession(String id){return repository.remove(id);}
 public List<ClickConsistencyHistoryEntry>getHistory(){return history.list();}
 public List<ClickConsistencyEvent>getEvents(){return events.snapshot();}
 public String format(ClickConsistencyAnalysis a){return new ClickConsistencyReportFormatter().format(a);}
 public void clear(){repository.clear();history.clear();events.clear();}
}
