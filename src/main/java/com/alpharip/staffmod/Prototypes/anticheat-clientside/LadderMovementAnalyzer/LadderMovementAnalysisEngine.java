package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
/** Calculates distribution and adjacent-sequence metrics without assigning game semantics. */
public final class LadderMovementAnalysisEngine {
 public LadderMovementStatistics analyze(LadderMovementSnapshot s){List<Double> a=s.getValues(),sorted=new ArrayList<Double>(a);Collections.sort(sorted);int n=a.size(),neg=0,zero=0,pos=0,up=0,down=0,eq=0;double sum=0,change=0;
 for(int i=0;i<n;i++){double v=a.get(i);sum+=v;if(v<0)neg++;else if(v>0)pos++;else zero++;if(i>0){double d=v-a.get(i-1);change+=Math.abs(d);if(d>0)up++;else if(d<0)down++;else eq++;}}
 double mean=n==0?0:sum/n,variance=0;for(double v:a){double d=v-mean;variance+=d*d;}if(n>0)variance/=n;
 double median=n==0?0:(n%2==1?sorted.get(n/2):(sorted.get(n/2-1)+sorted.get(n/2))/2.0D);
 return new LadderMovementStatistics(n,neg,zero,pos,up,down,eq,n==0?0:sorted.get(0),n==0?0:sorted.get(n-1),mean,median,percentile(sorted,.90),percentile(sorted,.95),Math.sqrt(variance),n<2?0:change/(n-1));
 }
 private double percentile(List<Double> v,double p){if(v.isEmpty())return 0;int i=(int)Math.ceil(p*v.size())-1;return v.get(Math.max(0,Math.min(i,v.size()-1)));}
}