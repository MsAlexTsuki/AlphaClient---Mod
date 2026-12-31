package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Computes distribution and sequence metrics without interpreting game physics. */
public final class KnockbackMovementAnalysisEngine {
 public KnockbackMovementStatistics analyze(KnockbackMovementSnapshot snapshot){List<Double> sorted=new ArrayList<Double>(snapshot.getValues());Collections.sort(sorted);int n=sorted.size(),neg=0,zero=0,pos=0,rise=0,fall=0,equal=0;double sum=0,adjacent=0;
  for(int i=0;i<n;i++){double v=snapshot.getValues().get(i);sum+=v;if(v<0)neg++;else if(v>0)pos++;else zero++;if(i>0){double d=v-snapshot.getValues().get(i-1);adjacent+=Math.abs(d);if(d>0)rise++;else if(d<0)fall++;else equal++;}}
  if(n==0)return new KnockbackMovementStatistics(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,false);
  double mean=sum/n,variance=0;for(Double v:sorted){double d=v-mean;variance+=d*d;}
  return new KnockbackMovementStatistics(n,neg,zero,pos,rise,fall,equal,sorted.get(0),sorted.get(n-1),mean,median(sorted),percentile(sorted,.90D),percentile(sorted,.95D),Math.sqrt(variance/n),n>1?adjacent/(n-1):0,true);
 }
 private double median(List<Double>s){int n=s.size();return n%2==1?s.get(n/2):(s.get(n/2-1)+s.get(n/2))/2.0D;}
 private double percentile(List<Double>s,double p){int i=(int)Math.ceil(p*s.size())-1;return s.get(Math.max(0,Math.min(i,s.size()-1)));}
}
