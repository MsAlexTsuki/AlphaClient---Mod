package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Coordinates explicit velocity ingestion and pairwise speed-loss analysis. */
public final class AimDecelerationService {
 private static final int EVENT_LIMIT=256;private final AimVelocityRepository repository;private final AimDecelerationSettings settings;private final AimVelocityClock clock;private final List<AimDecelerationEvent> events=new ArrayList<AimDecelerationEvent>();
 public AimDecelerationService(AimDecelerationSettings settings,AimVelocityClock clock){this(createRepository(settings),settings,clock);}
 private static AimVelocityRepository createRepository(AimDecelerationSettings s){if(s==null)throw new IllegalArgumentException("Settings are required");return new InMemoryAimVelocityRepository(s.getMaxSamples());}
 public AimDecelerationService(AimVelocityRepository repository,AimDecelerationSettings settings,AimVelocityClock clock){if(repository==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies are required");this.repository=repository;this.settings=settings;this.clock=clock;}
 public synchronized AimVelocitySampleResult record(String sourceId,double velocity){return record(new AimVelocitySample(sourceId,clock.currentTimeMillis(),velocity));}
 public synchronized AimVelocitySampleResult record(AimVelocitySample sample){
  if(!settings.isEnabled())return AimVelocitySampleResult.of(AimVelocitySampleResult.Status.DISABLED,"Deceleration analysis is disabled",sample);
  String error=AimVelocityValidator.validate(sample);if(error!=null)return AimVelocitySampleResult.of(AimVelocitySampleResult.Status.INVALID_SAMPLE,error,sample);
  if(!repository.add(sample))return AimVelocitySampleResult.of(AimVelocitySampleResult.Status.STORAGE_REJECTED,"Repository rejected the sample",sample);
  event(new AimDecelerationEvent(AimDecelerationEventType.RECORDED,clock.currentTimeMillis(),sample.getSourceId(),1));
  return AimVelocitySampleResult.of(AimVelocitySampleResult.Status.ACCEPTED,"Velocity sample recorded",sample);
 }
 public synchronized AimDecelerationAnalysisResult analyze(AimVelocityQuery query){
  AimVelocityQuery q=query==null?AimVelocityQuery.all():query;List<AimVelocitySample> filtered=AimVelocityFilter.apply(repository.snapshot(),q);
  List<AimVelocitySample> window=AimVelocityWindow.latest(filtered,settings.getWindowSize());
  List<AimDecelerationObservation> observations=new ArrayList<AimDecelerationObservation>();List<AimDecelerationAnomaly> anomalies=new ArrayList<AimDecelerationAnomaly>();
  for(int i=1;i<window.size();i++){AimVelocitySample previous=window.get(i-1),current=window.get(i);
   if(!previous.getSourceId().equals(current.getSourceId())||current.getTimestampMillis()<=previous.getTimestampMillis())continue;
   AimDecelerationObservation o=new AimDecelerationObservation(previous,current,settings.getSteadySpeedDelta());observations.add(o);
   if(settings.getMinimumDeceleration()>0&&o.getDecelerationRate()>settings.getMinimumDeceleration())anomalies.add(new AimDecelerationAnomaly(o,settings.getMinimumDeceleration()));
  }
  AimDecelerationStatistics stats=AimDecelerationStatistics.calculate(observations);AimDecelerationTrend trend=AimDecelerationTrend.INSUFFICIENT_DATA;
  if(observations.size()>=2){double diff=observations.get(observations.size()-1).getDecelerationRate()-observations.get(0).getDecelerationRate();
   trend=Math.abs(diff)<1.0E-9?AimDecelerationTrend.STABLE:(diff>0?AimDecelerationTrend.INCREASING:AimDecelerationTrend.DECREASING);}
  AimDecelerationAnalysisResult result=new AimDecelerationAnalysisResult(window,observations,anomalies,stats,trend);
  event(new AimDecelerationEvent(AimDecelerationEventType.ANALYZED,clock.currentTimeMillis(),q.getSourceId(),anomalies.size()));return result;
 }
 public synchronized int size(){return repository.size();}
 public synchronized List<AimDecelerationEvent> getRecentEvents(){return Collections.unmodifiableList(new ArrayList<AimDecelerationEvent>(events));}
 public synchronized void reset(){repository.clear();event(new AimDecelerationEvent(AimDecelerationEventType.RESET,clock.currentTimeMillis(),null,0));}
 private void event(AimDecelerationEvent e){while(events.size()>=EVENT_LIMIT)events.remove(0);events.add(e);}
}