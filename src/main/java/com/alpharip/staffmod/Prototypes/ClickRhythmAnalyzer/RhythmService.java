package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Coordinates validation, calculation, optional storage, bounded history and local diagnostics. */
public final class RhythmService {
 private final RhythmSettings settings;private final RhythmValidator validator=new RhythmValidator();private final RhythmAnalyzerEngine engine=new RhythmAnalyzerEngine();private final RhythmRepository repository;private final RhythmHistory history;private final RhythmEventLog events;
 public RhythmService(RhythmSettings s){this(s,new InMemoryRhythmRepository(),new InMemoryRhythmHistory(s==null?100:s.getHistoryLimit()),new RhythmEventLog(500));}
 public RhythmService(RhythmSettings s,RhythmRepository r,RhythmHistory h,RhythmEventLog e){settings=s==null?RhythmSettings.defaults():s;repository=r;history=h;events=e;}
 public RhythmResult analyze(RhythmSession session,long analyzedAt){RhythmValidationResult v=validator.validate(session,settings);if(!v.isValid()){event(RhythmEventType.ANALYSIS_REJECTED,session==null?null:session.getId(),"Session validation failed.",analyzedAt);return new RhythmResult(RhythmResultCode.INVALID_SESSION,"Session validation failed.",null,v);}
 if(repository!=null&&repository.find(session.getId())!=null)return new RhythmResult(RhythmResultCode.DUPLICATE_SESSION,"Session ID already exists.",null,v);RhythmAnalysis a=engine.analyze(session,settings,analyzedAt);
 if(repository!=null&&!repository.save(a))return new RhythmResult(RhythmResultCode.DUPLICATE_SESSION,"Session could not be stored; ID may already exist.",null,v);if(history!=null)history.add(new RhythmHistoryEntry(a,analyzedAt));event(RhythmEventType.ANALYSIS_ACCEPTED,session.getId(),"Analysis completed.",analyzedAt);return new RhythmResult(RhythmResultCode.ACCEPTED,"Analysis completed.",a,v);}
 public RhythmAnalysis find(String id){return repository==null?null:repository.find(id);}public List<RhythmAnalysis> list(RhythmQuery q){return new RhythmFilter().apply(repository==null?Collections.<RhythmAnalysis>emptyList():repository.list(),q);}
 public RhythmResult remove(String id,long now){if(repository==null||!repository.remove(id))return new RhythmResult(RhythmResultCode.NOT_FOUND,"Session was not found.",null,null);event(RhythmEventType.SESSION_REMOVED,id,"Session removed.",now);return new RhythmResult(RhythmResultCode.REMOVED,"Session removed.",null,null);}
 public void clearHistory(long now){if(history!=null)history.clear();event(RhythmEventType.HISTORY_CLEARED,null,"Analysis history cleared.",now);}
 public List<RhythmHistoryEntry> history(){return history==null?Collections.<RhythmHistoryEntry>emptyList():history.listNewestFirst();}public List<RhythmEvent> events(){return events==null?Collections.<RhythmEvent>emptyList():events.snapshot();}
 public String report(RhythmResult r){return new RhythmReportFormatter().format(r);}private void event(RhythmEventType t,String id,String m,long now){if(events!=null)events.add(new RhythmEvent(t,id,m,now));}
}
