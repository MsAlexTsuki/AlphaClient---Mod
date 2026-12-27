package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Coordinates explicit scalar change ingestion, filtering, classification, and analysis. */
public final class AimChangeService {
 private static final int EVENT_LIMIT=256; private final AimChangeRepository repository; private final AimChangeSettings settings; private final AimChangeClock clock; private final List<AimChangeEvent> events=new ArrayList<AimChangeEvent>();
 public AimChangeService(AimChangeSettings settings,AimChangeClock clock){this(createRepository(settings),settings,clock);}
 private static AimChangeRepository createRepository(AimChangeSettings s){if(s==null)throw new IllegalArgumentException("Settings are required");return new InMemoryAimChangeRepository(s.getMaxSamples());}
 public AimChangeService(AimChangeRepository repository,AimChangeSettings settings,AimChangeClock clock){if(repository==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies are required");this.repository=repository;this.settings=settings;this.clock=clock;}
 public synchronized AimChangeSampleResult record(String sourceId,double value){return record(new AimChangeSample(sourceId,clock.currentTimeMillis(),value));}
 public synchronized AimChangeSampleResult record(AimChangeSample sample){
  if(!settings.isEnabled())return AimChangeSampleResult.of(AimChangeSampleResult.Status.DISABLED,"Aim change analysis is disabled",sample);
  String error=AimChangeValidator.validate(sample);if(error!=null)return AimChangeSampleResult.of(AimChangeSampleResult.Status.INVALID_SAMPLE,error,sample);
  if(!repository.add(sample))return AimChangeSampleResult.of(AimChangeSampleResult.Status.STORAGE_REJECTED,"Repository rejected the sample",sample);
  event(new AimChangeEvent(AimChangeEventType.RECORDED,clock.currentTimeMillis(),sample.getSourceId(),1));
  return AimChangeSampleResult.of(AimChangeSampleResult.Status.ACCEPTED,"Aim change recorded",sample);
 }
 public synchronized AimChangeAnalysisResult analyze(AimChangeQuery query){
  AimChangeQuery q=query==null?AimChangeQuery.all():query;
  List<AimChangeSample> filtered=AimChangeFilter.apply(repository.snapshot(),q),window=AimChangeWindow.latest(filtered,settings.getWindowSize());
  List<AimChangeObservation> observations=new ArrayList<AimChangeObservation>();List<AimChangeAnomaly> anomalies=new ArrayList<AimChangeAnomaly>();
  for(AimChangeSample s:window){observations.add(new AimChangeObservation(s,settings.getNeutralThreshold()));
   if(settings.getSpikeThreshold()>0&&Math.abs(s.getValue())>settings.getSpikeThreshold())anomalies.add(new AimChangeAnomaly(s.getSourceId(),s.getTimestampMillis(),s.getValue(),settings.getSpikeThreshold()));}
  AimChangeStatistics stats=AimChangeStatistics.calculate(window);AimChangeTrend trend=AimChangeTrend.INSUFFICIENT_DATA;
  if(window.size()>=2){double diff=window.get(window.size()-1).getValue()-window.get(0).getValue();trend=Math.abs(diff)<1.0E-9?AimChangeTrend.STABLE:(diff>0?AimChangeTrend.INCREASING:AimChangeTrend.DECREASING);}
  AimChangeAnalysisResult result=new AimChangeAnalysisResult(window,observations,anomalies,stats,trend);
  event(new AimChangeEvent(AimChangeEventType.ANALYZED,clock.currentTimeMillis(),q.getSourceId(),anomalies.size()));return result;
 }
 public synchronized List<AimChangeEvent> getRecentEvents(){return Collections.unmodifiableList(new ArrayList<AimChangeEvent>(events));}
 public synchronized int size(){return repository.size();}
 public synchronized void reset(){repository.clear();event(new AimChangeEvent(AimChangeEventType.RESET,clock.currentTimeMillis(),null,0));}
 private void event(AimChangeEvent e){while(events.size()>=EVENT_LIMIT)events.remove(0);events.add(e);}
}