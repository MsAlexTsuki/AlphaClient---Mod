package com.alpharip.staffmod.staffops.ideas;

/** Computes descriptive response differences; it does not judge legitimate knockback. */
public final class KnockbackAnalysisEngine {
 public KnockbackStatistics analyze(KnockbackSnapshot snapshot){int finite=0,nonFinite=0,negativeExpected=0,negativeObserved=0,zero=0,positive=0,negative=0,outOfOrder=0;double expectedSum=0,observedSum=0,differenceSum=0,absoluteSum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;long first=0,last=0,previous=0;
  for(int i=0;i<snapshot.size();i++){KnockbackAnalyzer.Response r=snapshot.getResponses().get(i);long timestamp=r.getTimestampMillis();if(i==0)first=timestamp;else if(timestamp<previous)outOfOrder++;previous=timestamp;last=timestamp;
   double e=r.getExpectedDistance(),o=r.getObservedDistance(),d=r.getDifference();if(!finite(e)||!finite(o)||!finite(d)){nonFinite++;continue;}finite++;if(e<0)negativeExpected++;if(o<0)negativeObserved++;if(d==0)zero++;else if(d>0)positive++;else negative++;expectedSum+=e;observedSum+=o;differenceSum+=d;absoluteSum+=Math.abs(d);if(d<min)min=d;if(d>max)max=d;
  }boolean has=finite>0;return new KnockbackStatistics(snapshot.size(),finite,nonFinite,negativeExpected,negativeObserved,zero,positive,negative,outOfOrder,has,has?expectedSum/finite:0,has?observedSum/finite:0,has?differenceSum/finite:0,has?absoluteSum/finite:0,has?min:0,has?max:0,first,last);
 }
 private boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}
