package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
/** Rate is based only on finalized records explicitly marked reversed. */
public final class AppealReversalService {
 private final AppealReversalSettings settings;private final AppealReversalRepository repository;private final AppealReversalValidator validator=new AppealReversalValidator();
 private final AppealReversalFilter filter=new AppealReversalFilter();private final AppealReversalClock clock;private final AppealReversalHistory history;
 public AppealReversalService(){this(AppealReversalSettings.defaults(),new SystemAppealReversalClock());}
 public AppealReversalService(AppealReversalSettings s,AppealReversalClock c){if(s==null||c==null)throw new IllegalArgumentException("settings and clock required");
 settings=s;clock=c;repository=new InMemoryAppealReversalRepository(s.getMaxRecords());history=new AppealReversalHistory(s.getMaxHistory());}
 public synchronized AppealReversalResult record(AppealReversalRecord r){
 if(!settings.isEnabled())return AppealReversalResult.of(AppealReversalResult.Code.DISABLED,"Recording is disabled.");
 String error=validator.validate(r);if(error!=null)return AppealReversalResult.of(AppealReversalResult.Code.INVALID,error);
 if(!repository.add(r))return AppealReversalResult.of(AppealReversalResult.Code.DUPLICATE,"Duplicate record ID or record capacity reached.");
 history.add(new AppealReversalEvent(AppealReversalEventType.RECORD_ADDED,clock.now(),r.getRecordId()));
 return AppealReversalResult.of(AppealReversalResult.Code.ACCEPTED,"Record accepted.");}
 public synchronized AppealReversalAnalysis analyze(AppealReversalQuery q){
 if(q==null)q=AppealReversalQuery.all();List<AppealReversalRecord> selected=filter.apply(repository.snapshot(),q);
 int reversed=0;Map<String,int[]> groups=new LinkedHashMap<String,int[]>();
 for(AppealReversalRecord r:selected){if(r.isReversed())reversed++;int[] c=groups.get(r.getCategory());if(c==null){c=new int[2];groups.put(r.getCategory(),c);}c[0]++;if(r.isReversed())c[1]++;}
 List<AppealReversalBreakdown> out=new ArrayList<AppealReversalBreakdown>();
 for(Map.Entry<String,int[]> e:groups.entrySet())out.add(new AppealReversalBreakdown(e.getKey(),new AppealReversalStatistics(e.getValue()[0],e.getValue()[1])));
 history.add(new AppealReversalEvent(AppealReversalEventType.ANALYSIS_REQUESTED,clock.now(),null));
 return new AppealReversalAnalysis(new AppealReversalStatistics(selected.size(),reversed),out,new AppealReversalTrend(new ArrayList<AppealReversalTrendPoint>()));}
 public List<AppealReversalRecord> snapshot(){return repository.snapshot();}public List<AppealReversalEvent> history(){return history.snapshot();}
 public synchronized void clear(){repository.clear();history.add(new AppealReversalEvent(AppealReversalEventType.RECORDS_CLEARED,clock.now(),null));}
}