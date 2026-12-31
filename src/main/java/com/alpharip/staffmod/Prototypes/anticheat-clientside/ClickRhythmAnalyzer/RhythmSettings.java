package com.alpharip.staffmod.clickrhythmanalyzer;
/** Immutable bounded limits and descriptive thresholds. */
public final class RhythmSettings {
 private final int maximumTimestamps,histogramBuckets,historyLimit,windowSize;private final double steadyCv,variableCv,highVariationCv,patternTolerance;
 public RhythmSettings(int max,int buckets,int history,int window,double steady,double variable,double high,double tolerance){
 maximumTimestamps=clamp(max,3,100000);histogramBuckets=clamp(buckets,1,100);historyLimit=clamp(history,1,10000);windowSize=clamp(window,2,10000);
 steadyCv=valid(steady,.05D);variableCv=Math.max(steadyCv,valid(variable,.15D));highVariationCv=Math.max(variableCv,valid(high,.35D));
 patternTolerance=Math.max(.01D,Math.min(.90D,Double.isNaN(tolerance)||Double.isInfinite(tolerance)?.15D:tolerance));}
 private static int clamp(int v,int a,int b){return Math.max(a,Math.min(b,v));} private static double valid(double v,double d){return Double.isNaN(v)||Double.isInfinite(v)||v<0?d:v;}
 public static RhythmSettings defaults(){return new RhythmSettings(10000,12,100,10,.05D,.15D,.35D,.15D);}
 public int getMaximumTimestamps(){return maximumTimestamps;} public int getHistogramBuckets(){return histogramBuckets;} public int getHistoryLimit(){return historyLimit;} public int getWindowSize(){return windowSize;}
 public double getSteadyCv(){return steadyCv;} public double getVariableCv(){return variableCv;} public double getHighVariationCv(){return highVariationCv;} public double getPatternTolerance(){return patternTolerance;}
}
