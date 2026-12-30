package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencyStatisticsCalculator {
 public RotationConsistencyStatistics calculate(List<RotationConsistencySample> samples){
  if(samples==null||samples.isEmpty())return new RotationConsistencyStatistics(0,0,0,0,0,0,0,0,0,0);
  List<Double> sorted=new ArrayList<Double>();double min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY,mean=0;
  for(RotationConsistencySample s:samples){double v=s.getValue();sorted.add(v);min=Math.min(min,v);max=Math.max(max,v);mean+=v/samples.size();}
  Collections.sort(sorted);double variance=0;for(double v:sorted){double d=v-mean;variance+=d*d/sorted.size();}
  return new RotationConsistencyStatistics(sorted.size(),min,max,mean,percentile(sorted,.5),percentile(sorted,.25),percentile(sorted,.75),variance,Math.sqrt(variance),max-min);
 }
 private double percentile(List<Double> a,double p){if(a.size()==1)return a.get(0);double pos=p*(a.size()-1);int lo=(int)Math.floor(pos),hi=(int)Math.ceil(pos);return a.get(lo)+(a.get(hi)-a.get(lo))*(pos-lo);}
}