package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Calculates descriptive metrics for caller-supplied ordered numeric observations. */
public final class DamageMovementEngine {
 public DamageMovementAnalysis analyze(List<Double> values,DamageMovementSettings settings){
  DamageMovementValidation validation=new DamageMovementValidator().validate(values,settings);
  if(!validation.isValid())return new DamageMovementAnalysis(validation,Collections.<DamageMovementResult>emptyList(),null,DamageMovementTrend.INSUFFICIENT_DATA);
  List<DamageMovementResult> out=new ArrayList<DamageMovementResult>();List<Double> sorted=new ArrayList<Double>(values);
  if(values.isEmpty())return new DamageMovementAnalysis(validation,out,new DamageMovementStatistics(0,0,0,0,0,0,0,0,0,0,0,0,0,0),DamageMovementTrend.INSUFFICIENT_DATA);
  Collections.sort(sorted);double sum=0,min=values.get(0),max=values.get(0),sq=0,abs=0,total=0;int pos=0,neg=0,flat=0,sig=0;
  for(int i=0;i<values.size();i++){double v=values.get(i);sum+=v;min=Math.min(min,v);max=Math.max(max,v);double d=i==0?0:v-values.get(i-1);if(i>0){total+=d;abs+=Math.abs(d);if(d>0)pos++;else if(d<0)neg++;else flat++;if(Math.abs(d)>=settings.getSignificantDelta()&&settings.getSignificantDelta()>0)sig++;}out.add(new DamageMovementResult(i,v,d,i>0&&settings.getSignificantDelta()>0&&Math.abs(d)>=settings.getSignificantDelta()));}
  double mean=sum/values.size();for(Double v:values){double d=v-mean;sq+=d*d;}
  double median=sorted.size()%2==1?sorted.get(sorted.size()/2):(sorted.get(sorted.size()/2-1)+sorted.get(sorted.size()/2))/2.0D;
  DamageMovementTrend trend=values.size()<2?DamageMovementTrend.INSUFFICIENT_DATA:pos>0&&neg==0?DamageMovementTrend.INCREASING:neg>0&&pos==0?DamageMovementTrend.DECREASING:pos==0&&neg==0?DamageMovementTrend.FLAT:DamageMovementTrend.MIXED;
  DamageMovementStatistics stats=new DamageMovementStatistics(values.size(),pos,neg,flat,sig,min,max,mean,median,Math.sqrt(sq/values.size()),values.get(0),values.get(values.size()-1),total,values.size()>1?abs/(values.size()-1):0);
  return new DamageMovementAnalysis(validation,out,stats,trend);
 }
}
