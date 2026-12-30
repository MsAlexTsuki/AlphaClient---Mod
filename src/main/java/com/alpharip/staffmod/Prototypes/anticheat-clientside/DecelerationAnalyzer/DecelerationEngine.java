package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Calculates first and second discrete differences; no timestamps or physical units are assumed. */
public final class DecelerationEngine {
 public DecelerationAnalysis analyze(List<Double> values,DecelerationSettings settings){
  DecelerationValidation validation=new DecelerationValidator().validate(values,settings);
  if(!validation.isValid())return new DecelerationAnalysis(validation,null,null,null,DecelerationTrend.INSUFFICIENT_DATA);
  List<DecelerationSample> samples=new ArrayList<DecelerationSample>();List<DecelerationStep> steps=new ArrayList<DecelerationStep>();
  if(values.isEmpty())return new DecelerationAnalysis(validation,samples,steps,new DecelerationStatistics(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),DecelerationTrend.INSUFFICIENT_DATA);
  double min=values.get(0),max=values.get(0),sum=0,total=0,abs=0,secondSum=0,largestDecrease=0;int dec=0,inc=0,flat=0,sig=0;
  double previousChange=0;
  for(int i=0;i<values.size();i++){
   double value=values.get(i);samples.add(new DecelerationSample(i,value));sum+=value;min=Math.min(min,value);max=Math.max(max,value);
   double change=i==0?0.0D:value-values.get(i-1);double second=i<2?0.0D:change-previousChange;
   if(i>0){total+=change;abs+=Math.abs(change);if(change<0){dec++;largestDecrease=Math.max(largestDecrease,-change);if(-change>=settings.getMinimumDecrease()&&settings.getMinimumDecrease()>0)sig++;}else if(change>0)inc++;else flat++;if(i>=2)secondSum+=second;}
   steps.add(new DecelerationStep(i,value,change,second,change<0,i>0&&settings.getMinimumDecrease()>0&&-change>=settings.getMinimumDecrease()));
   previousChange=change;
  }
  DecelerationTrend trend=values.size()<2?DecelerationTrend.INSUFFICIENT_DATA:dec>0&&inc==0?DecelerationTrend.DECREASING:inc>0&&dec==0?DecelerationTrend.INCREASING:dec==0&&inc==0?DecelerationTrend.FLAT:DecelerationTrend.MIXED;
  DecelerationStatistics stats=new DecelerationStatistics(values.size(),dec,inc,flat,sig,min,max,sum/values.size(),values.get(0),values.get(values.size()-1),total,values.size()>1?total/(values.size()-1):0,values.size()>1?abs/(values.size()-1):0,values.size()>2?secondSum/(values.size()-2):0,largestDecrease);
  return new DecelerationAnalysis(validation,samples,steps,stats,trend);
 }
}
