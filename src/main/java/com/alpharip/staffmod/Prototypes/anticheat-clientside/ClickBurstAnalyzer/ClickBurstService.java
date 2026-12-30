package com.alpharip.staffmod.clickburstanalyzer;

import java.util.List;
/** Coordinates validation, analysis, repository storage and bounded local diagnostics. */
public final class ClickBurstService {
 private final ClickBurstSettings settings; private final ClickBurstValidator validator=new ClickBurstValidator(); private final ClickBurstAnalyzerEngine engine=new ClickBurstAnalyzerEngine();
 private final ClickBurstRepository repository; private final ClickBurstHistory history; private final ClickBurstEventLog events;
 public ClickBurstService(ClickBurstSettings settings,ClickBurstRepository repository,ClickBurstHistory history){
  this.settings=settings==null?ClickBurstSettings.defaults():settings;this.repository=repository==null?new InMemoryClickBurstRepository():repository;
  this.history=history==null?new InMemoryClickBurstHistory(this.settings.getHistoryLimit()):history;events=new ClickBurstEventLog(this.settings.getHistoryLimit());
 }
 public ClickBurstResult analyze(ClickBurstSession session,long analyzedAtMillis){
  ClickBurstValidationResult v=validator.validate(session,settings);
  if(!v.isValid()){String m=v.getIssues().get(0).getMessage();events.add(new ClickBurstEvent(ClickBurstEventType.SESSION_REJECTED,session==null?"":session.getId(),m,analyzedAtMillis));return new ClickBurstResult(ClickBurstResultCode.INVALID_SESSION,m,null);}
  ClickBurstAnalysis a=engine.analyze(session,settings);history.add(new ClickBurstHistoryEntry(a,analyzedAtMillis));events.add(new ClickBurstEvent(ClickBurstEventType.SESSION_ANALYZED,session.getId(),"Session analyzed.",analyzedAtMillis));
  return new ClickBurstResult(ClickBurstResultCode.ACCEPTED,"Analysis completed.",a);
 }
 public boolean saveSession(ClickBurstSession s){return validator.validate(s,settings).isValid()&&repository.save(s);}
 public ClickBurstSession findSession(String id){return repository.find(id);}
 public List<ClickBurstSession> listSessions(ClickBurstQuery q){return new ClickBurstFilter().apply(repository.list(),q);}
 public boolean removeSession(String id){return repository.remove(id);}
 public List<ClickBurstHistoryEntry> getHistory(){return history.list();}
 public List<ClickBurstEvent> getEvents(){return events.snapshot();}
 public String format(ClickBurstAnalysis a){return new ClickBurstReportFormatter().format(a);}
 public void clear(){repository.clear();history.clear();events.clear();}
}
