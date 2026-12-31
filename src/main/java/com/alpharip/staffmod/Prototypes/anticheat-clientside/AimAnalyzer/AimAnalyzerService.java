package com.alpharip.staffmod.Prototypes.AimAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Coordinates explicit aim-sample ingestion and numerical analysis. */
public final class AimAnalyzerService {
 private static final int EVENT_LIMIT=256;
 private final AimRepository repository; private final AimAnalysisSettings settings; private final AimClock clock;
 private final List<AimEvent> events=new ArrayList<AimEvent>();
 public AimAnalyzerService(AimAnalysisSettings settings,AimClock clock){this(createRepository(settings),settings,clock);}
 private static AimRepository createRepository(AimAnalysisSettings settings){if(settings==null)throw new IllegalArgumentException("Settings are required");return new InMemoryAimRepository(settings.getMaxSamples());}
 public AimAnalyzerService(AimRepository repository,AimAnalysisSettings settings,AimClock clock){
  if(repository==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies are required");
  this.repository=repository;this.settings=settings;this.clock=clock;
 }
 public synchronized AimSampleResult record(String sourceId,float yaw,float pitch){return record(new AimSample(sourceId,clock.currentTimeMillis(),yaw,pitch));}
 public synchronized AimSampleResult record(AimSample sample){
  if(!settings.isEnabled())return AimSampleResult.of(AimSampleResult.Status.DISABLED,"Aim analysis is disabled",sample);
  String error=AimValidator.validate(sample);
  if(error!=null)return AimSampleResult.of(AimSampleResult.Status.INVALID_SAMPLE,error,sample);
  if(!repository.add(sample))return AimSampleResult.of(AimSampleResult.Status.STORAGE_REJECTED,"Repository rejected the sample",sample);
  addEvent(new AimEvent(AimEventType.SAMPLE_RECORDED,clock.currentTimeMillis(),sample.getSourceId(),1));
  return AimSampleResult.of(AimSampleResult.Status.ACCEPTED,"Sample recorded",sample);
 }
 public synchronized AimAnalysisResult analyze(AimQuery query){
  AimQuery effective=query==null?AimQuery.all():query;
  List<AimSample> filtered=AimFilter.apply(repository.snapshot(),effective);
  List<AimSample> window=AimWindow.latest(filtered,settings.getWindowSize());
  List<AimRotationDelta> deltas=new ArrayList<AimRotationDelta>(); List<AimAnomaly> anomalies=new ArrayList<AimAnomaly>();
  double previousSpeed=Double.NaN; long previousEnd=0L;
  for(int i=1;i<window.size();i++){
   AimSample previous=window.get(i-1),current=window.get(i);
   AimRotationDelta delta=AimRotationDelta.between(previous,current); if(delta==null){previousSpeed=Double.NaN;previousEnd=0L;continue;} deltas.add(delta);
   if(settings.getMaxAngularSpeed()>0.0D&&delta.getAngularSpeed()>settings.getMaxAngularSpeed())
    anomalies.add(new AimAnomaly(AimAnomalyType.ANGULAR_SPEED,current.getSourceId(),current.getTimestampMillis(),delta.getAngularSpeed(),settings.getMaxAngularSpeed()));
   if(!Double.isNaN(previousSpeed)){
    long elapsed=current.getTimestampMillis()-previousEnd;
    if(elapsed>0L&&settings.getMaxAngularAcceleration()>0.0D){
     double acceleration=Math.abs(delta.getAngularSpeed()-previousSpeed)/(elapsed/1000.0D);
     if(acceleration>settings.getMaxAngularAcceleration())
      anomalies.add(new AimAnomaly(AimAnomalyType.ANGULAR_ACCELERATION,current.getSourceId(),current.getTimestampMillis(),acceleration,settings.getMaxAngularAcceleration()));
    }
   }
   previousSpeed=delta.getAngularSpeed(); previousEnd=current.getTimestampMillis();
  }
  AimStatistics stats=AimStatistics.calculate(deltas);
  AimTrend trend=AimTrend.INSUFFICIENT_DATA;
  if(deltas.size()>=2){double change=deltas.get(deltas.size()-1).getAngularSpeed()-deltas.get(0).getAngularSpeed();
   trend=Math.abs(change)<0.0001D?AimTrend.STABLE:(change>0.0D?AimTrend.INCREASING:AimTrend.DECREASING);}
  AimAnalysisResult result=new AimAnalysisResult(window,deltas,anomalies,stats,trend);
  addEvent(new AimEvent(AimEventType.ANALYSIS_COMPLETED,clock.currentTimeMillis(),effective.getSourceId(),anomalies.size()));
  return result;
 }
 public synchronized List<AimEvent> getRecentEvents(){return Collections.unmodifiableList(new ArrayList<AimEvent>(events));}
 public synchronized int size(){return repository.size();}
 public synchronized void clear(){repository.clear();addEvent(new AimEvent(AimEventType.CLEARED,clock.currentTimeMillis(),null,0));}
 private void addEvent(AimEvent event){while(events.size()>=EVENT_LIMIT)events.remove(0);events.add(event);}
}