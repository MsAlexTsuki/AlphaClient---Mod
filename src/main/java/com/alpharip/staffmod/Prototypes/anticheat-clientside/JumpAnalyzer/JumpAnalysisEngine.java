package com.alpharip.staffmod.staffops.ideas;

/** Calculates descriptive jump duration and height metrics without classifying cheats. */
public final class JumpAnalysisEngine {
 public JumpStatistics analyze(JumpSnapshot snapshot){
  int reversed=0,zero=0,positive=0,finite=0,nonFinite=0,negative=0;long minDuration=Long.MAX_VALUE,maxDuration=Long.MIN_VALUE;
  double durationSum=0.0D,minHeight=Double.POSITIVE_INFINITY,maxHeight=Double.NEGATIVE_INFINITY,heightSum=0.0D;
  for(JumpAnalyzer.Jump jump:snapshot.getJumps()){
   long start=jump.getStartMillis(),end=jump.getEndMillis();if(end<start)reversed++;long duration=jump.getDurationMillis();
   if(duration==0L)zero++;else positive++;if(duration<minDuration)minDuration=duration;if(duration>maxDuration)maxDuration=duration;durationSum+=(double)duration;
   double height=jump.getHeight();if(Double.isNaN(height)||Double.isInfinite(height)){nonFinite++;continue;}finite++;if(height<0.0D)negative++;if(height<minHeight)minHeight=height;if(height>maxHeight)maxHeight=height;heightSum+=height;
  }
  boolean hasDurations=snapshot.size()>0,hasHeights=finite>0;
  return new JumpStatistics(snapshot.size(),reversed,zero,positive,finite,nonFinite,negative,hasDurations,hasDurations?minDuration:0L,hasDurations?maxDuration:0L,hasDurations?durationSum/snapshot.size():0.0D,hasHeights,hasHeights?minHeight:0.0D,hasHeights?maxHeight:0.0D,hasHeights?heightSum/finite:0.0D);
 }
}
