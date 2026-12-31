package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.List;
public final class ClickIntervalService {
 private final ClickIntervalSettings settings;private final ClickIntervalValidator validator=new ClickIntervalValidator();private final ClickIntervalAnalyzerEngine engine=new ClickIntervalAnalyzerEngine();
 private final ClickIntervalRepository repository;private final ClickIntervalHistory history;private final ClickIntervalEventLog events;private final ClickIntervalFilter filter=new ClickIntervalFilter();private final ClickIntervalReportFormatter formatter=new ClickIntervalReportFormatter();
 public ClickIntervalService(ClickIntervalSettings settings){this(settings,null,null,null);}
 public ClickIntervalService(ClickIntervalSettings settings,ClickIntervalRepository repository,ClickIntervalHistory history,ClickIntervalEventLog events){
  this.settings=settings==null?ClickIntervalSettings.defaults():settings;this.repository=repository==null?new InMemoryClickIntervalRepository():repository;
  this.history=history==null?new InMemoryClickIntervalHistory(this.settings.getHistoryLimit()):history;this.events=events==null?new ClickIntervalEventLog(200):events;
 }
 public ClickIntervalResult analyze(ClickIntervalSession session,long analyzedAtMillis){
  ClickIntervalValidationResult validation=validator.validate(session,settings);
  if(!validation.isValid()){record(ClickIntervalEventType.ANALYSIS_REJECTED,session==null?null:session.getId(),"Session validation failed.",analyzedAtMillis);return new ClickIntervalResult(ClickIntervalResultCode.INVALID_SESSION,"Session validation failed with "+validation.getIssues().size()+" issue(s).",null);}
  ClickIntervalAnalysis analysis=engine.analyze(session,settings,analyzedAtMillis);history.add(analysis);record(ClickIntervalEventType.ANALYSIS_ACCEPTED,session.getId(),"Analysis completed.",analyzedAtMillis);
  return new ClickIntervalResult(ClickIntervalResultCode.ACCEPTED,"Click intervals analyzed.",analysis);
 }
 public synchronized ClickIntervalResult saveAndAnalyze(ClickIntervalSession session,long analyzedAtMillis){
  ClickIntervalValidationResult validation=validator.validate(session,settings);
  if(!validation.isValid())return analyze(session,analyzedAtMillis);
  if(repository.find(session.getId())!=null)return new ClickIntervalResult(ClickIntervalResultCode.DUPLICATE_SESSION,"Session ID already exists.",null);
  ClickIntervalResult result=analyze(session,analyzedAtMillis);if(!result.isAccepted())return result;
  if(!repository.save(session))return new ClickIntervalResult(ClickIntervalResultCode.DUPLICATE_SESSION,"Session ID already exists.",null);
  return result;
 }
 public ClickIntervalSession find(String id){return repository.find(id);}
 public List<ClickIntervalSession> list(ClickIntervalQuery query){return filter.filter(repository.list(),query);}
 public ClickIntervalResult remove(String id,long now){boolean removed=repository.remove(id);if(removed)record(ClickIntervalEventType.SESSION_REMOVED,id,"Session removed.",now);return new ClickIntervalResult(removed?ClickIntervalResultCode.REMOVED:ClickIntervalResultCode.SESSION_NOT_FOUND,removed?"Session removed.":"Session was not found.",null);}
 public void clearHistory(long now){history.clear();record(ClickIntervalEventType.HISTORY_CLEARED,null,"Analysis history cleared.",now);}
 public List<ClickIntervalHistoryEntry> getHistory(){return history.listNewestFirst();}
 public List<ClickIntervalEvent> getEvents(){return events.snapshot();}
 public String format(ClickIntervalAnalysis analysis){return formatter.format(analysis);}
 private void record(ClickIntervalEventType type,String id,String message,long now){events.add(new ClickIntervalEvent(type,id,message,now));}
}