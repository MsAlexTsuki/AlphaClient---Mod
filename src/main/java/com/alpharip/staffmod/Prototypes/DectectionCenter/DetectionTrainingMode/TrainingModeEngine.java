package com.alpharip.staffmod.detectioncenter.trainingmode;
/** Feature-specific domain algorithms for DetectionTrainingMode: attempt score and best-score summary. */
public final class TrainingModeEngine {
 public static final class Progress {public final int attempts;public final double average,best;private Progress(int n,double a,double b){attempts=n;average=a;best=b;}}
public Progress summarize(java.util.List<Double> scores){int n=0;double sum=0,best=Double.NEGATIVE_INFINITY;if(scores!=null)for(Double s:scores)if(s!=null&&!Double.isNaN(s)&&!Double.isInfinite(s)){n++;sum+=s;best=Math.max(best,s);}return new Progress(n,n==0?0D:sum/n,n==0?0D:best);}
}