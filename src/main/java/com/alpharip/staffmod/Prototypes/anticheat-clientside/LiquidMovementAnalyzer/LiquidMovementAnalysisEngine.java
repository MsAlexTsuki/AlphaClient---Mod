package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class LiquidMovementAnalysisEngine {
 public LiquidMovementStatistics analyze(LiquidMovementSnapshot snapshot){
  List<Double> values=snapshot.getValues();int n=values.size(),neg=0,zero=0,pos=0,up=0,down=0,same=0;double min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY,sum=0,change=0;
  for(int i=0;i<n;i++){double v=values.get(i);if(v<0)neg++;else if(v>0)pos++;else zero++;min=Math.min(min,v);max=Math.max(max,v);sum+=v;if(i>0){double d=v-values.get(i-1);if(d>0)up++;else if(d<0)down++;else same++;change+=Math.abs(d);}}
  List<Double> sorted=new ArrayList<Double>(values);Collections.sort(sorted);double median=n==0?0:(n%2==1?sorted.get(n/2):(sorted.get(n/2-1)+sorted.get(n/2))/2.0D);
  double mean=n==0?0:sum/n,variance=0;for(Double v:values){double d=v-mean;variance+=d*d;}
  return new LiquidMovementStatistics(n,neg,zero,pos,up,down,same,n==0?0:min,n==0?0:max,mean,median,n==0?0:Math.sqrt(variance/n),n<2?0:change/(n-1));
 }
}