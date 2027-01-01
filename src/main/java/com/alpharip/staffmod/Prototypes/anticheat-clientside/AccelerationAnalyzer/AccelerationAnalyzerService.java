package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;import java.util.UUID;
/** Explicit-input analyzer; does not hook game movement or infer physical units. */
public final class AccelerationAnalyzerService {
 private final AccelerationRepository repository;private final AccelerationSettings settings;private final AccelerationValidator validator;private final AccelerationClock clock;
 public AccelerationAnalyzerService(AccelerationRepository r,AccelerationSettings s,AccelerationValidator v,AccelerationClock c){if(r==null||s==null||v==null||c==null)throw new IllegalArgumentException("Dependencies required");repository=r;settings=s;validator=v;clock=c;}
 public synchronized AccelerationSampleResult record(double value,String source,long timestamp){
  if(!settings.isEnabled())return result(AccelerationSampleResult.Code.DISABLED,null,"Analyzer disabled");
  String error=validator.validate(value,timestamp,source);if(error!=null)return result(AccelerationSampleResult.Code.INVALID,null,error);
  List<AccelerationSample> all=repository.all();if(all.size()>=settings.getMaxSamples())return result(AccelerationSampleResult.Code.CAPACITY_REACHED,null,"Sample capacity reached");
  if(settings.isRequireMonotonicTimestamps()&&!all.isEmpty()&&timestamp<all.get(all.size()-1).getTimestamp())return result(AccelerationSampleResult.Code.OUT_OF_ORDER,null,"Timestamp precedes latest sample");
  AccelerationSample previous=all.isEmpty()?null:all.get(all.size()-1);AccelerationSample sample=new AccelerationSample(UUID.randomUUID().toString(),source,value,timestamp,all.size());
  if(!repository.add(sample))return result(AccelerationSampleResult.Code.INVALID,null,"Repository rejected sample");
  if(previous!=null){double delta=value-previous.getValue(),threshold=settings.getSuddenChangeThreshold();if(Math.abs(delta)>=threshold){
   AccelerationAnomalyType type=delta>=0?AccelerationAnomalyType.SUDDEN_INCREASE:AccelerationAnomalyType.SUDDEN_DECREASE;
   repository.addAnomaly(new AccelerationAnomaly(UUID.randomUUID().toString(),previous.getId(),sample.getId(),type,delta,threshold,clock.now()));
  }}
  return result(AccelerationSampleResult.Code.ACCEPTED,sample.getId(),"Sample recorded");
 }
 public synchronized AccelerationAnalysisResult analyzeLatest(){
  List<AccelerationSample> all=repository.all();AccelerationWindow w=new AccelerationWindow(all,settings.getWindowSize());double[] values=w.values();
  AccelerationTrend trend=trend(values);long from=w.size()==0?0:w.getSamples().get(0).getTimestamp(),to=w.size()==0?0:w.getSamples().get(w.size()-1).getTimestamp();
  return new AccelerationAnalysisResult(new AccelerationStatistics(values),trend,w.size(),from,to);
 }
 public synchronized AccelerationSummary summarize(){return new AccelerationSummary(repository.all(),repository.anomalies());}
 public synchronized List<AccelerationSample> samples(){return repository.all();}public synchronized List<AccelerationAnomaly> anomalies(){return repository.anomalies();}
 public synchronized void clear(){repository.clear();}
 private AccelerationTrend trend(double[] v){if(v.length<2)return AccelerationTrend.INSUFFICIENT_DATA;double delta=v[v.length-1]-v[0];double tolerance=Math.max(1.0E-9,Math.abs(v[0])*1.0E-6);return delta>tolerance?AccelerationTrend.INCREASING:delta< -tolerance?AccelerationTrend.DECREASING:AccelerationTrend.STABLE;}
 private AccelerationSampleResult result(AccelerationSampleResult.Code c,String id,String m){return new AccelerationSampleResult(c,id,m);}
}
