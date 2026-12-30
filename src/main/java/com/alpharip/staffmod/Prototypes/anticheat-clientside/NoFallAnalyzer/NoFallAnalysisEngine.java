package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Calculates literal landing/damage combinations; does not infer a cheat. */
public final class NoFallAnalysisEngine {
 public NoFallStatistics analyze(NoFallSnapshot snapshot,NoFallSettings settings){
 int landed=0,not=0,damage=0,noDamage=0,landedNoDamage=0,damageNoLanding=0,n=0;double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;
 for(NoFallAnalyzer.FallObservation o:snapshot.getObservations()){
  if(o.isLanded())landed++;else not++;if(o.isDamageReported())damage++;else noDamage++;
  if(o.isLanded()&&!o.isDamageReported())landedNoDamage++;if(!o.isLanded()&&o.isDamageReported())damageNoLanding++;
  double d=o.getFallDistance();if(settings.isIncludeDistanceStatistics()&&!Double.isNaN(d)&&!Double.isInfinite(d)){n++;sum+=d;if(d<min)min=d;if(d>max)max=d;}
 }
 return new NoFallStatistics(snapshot.size(),landed,not,damage,noDamage,landedNoDamage,damageNoLanding,n,sum,n==0?0:sum/n,n==0?0:min,n==0?0:max);
 }
}