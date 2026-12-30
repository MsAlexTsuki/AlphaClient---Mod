package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationStatisticsCalculator {
 public RotationStatistics calculate(List<RotationSample> samples){
  if(samples==null||samples.isEmpty())return new RotationStatistics(0,0,0,0,0,0);
  List<Double> v=new ArrayList<Double>();double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;
  for(RotationSample s:samples){double x=s.getMagnitude();v.add(x);sum+=x;min=Math.min(min,x);max=Math.max(max,x);}
  Collections.sort(v);return new RotationStatistics(v.size(),min,max,sum/v.size(),percentile(v,0.5),percentile(v,0.95));
 }
 private double percentile(List<Double> v,double p){if(v.size()==1)return v.get(0);double pos=p*(v.size()-1);int lo=(int)Math.floor(pos),hi=(int)Math.ceil(pos);double f=pos-lo;return v.get(lo)+(v.get(hi)-v.get(lo))*f;}
}