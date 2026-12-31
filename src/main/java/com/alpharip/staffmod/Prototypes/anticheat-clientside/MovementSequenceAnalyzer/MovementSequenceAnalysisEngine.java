package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Calculates distribution and adjacent-sequence metrics without reordering source observations. */
public final class MovementSequenceAnalysisEngine {
 public MovementSequenceStatistics analyze(MovementSequenceSnapshot snapshot,MovementSequenceSettings settings){
  List<Double> values=snapshot.getValues();List<Double> sorted=new ArrayList<Double>(values);Collections.sort(sorted);int n=values.size();
  int neg=0,zero=0,pos=0,rise=0,fall=0,equal=0;double sum=0,stepSum=0;
  for(int i=0;i<n;i++){double v=values.get(i);sum+=v;if(v<0)neg++;else if(v>0)pos++;else zero++;
   if(i>0){double d=v-values.get(i-1);if(d>0)rise++;else if(d<0)fall++;else equal++;stepSum+=Math.abs(d);}
  }
  double mean=n==0?0:sum/n,min=n==0?0:sorted.get(0),max=n==0?0:sorted.get(n-1);
  double median=n==0?0:(n%2==1?sorted.get(n/2):(sorted.get(n/2-1)+sorted.get(n/2))/2.0D);
  double variance=0;for(Double v:values){double d=v-mean;variance+=d*d;}if(n>0)variance/=n;
  double p90=settings.isIncludePercentiles()&&n>0?sorted.get((int)Math.ceil(.90D*n)-1):Double.NaN;
  double p95=settings.isIncludePercentiles()&&n>0?sorted.get((int)Math.ceil(.95D*n)-1):Double.NaN;
  return new MovementSequenceStatistics(n,neg,zero,pos,rise,fall,equal,sum,mean,min,max,median,variance,Math.sqrt(variance),n>1?stepSum/(n-1):0,p90,p95);
 }
}