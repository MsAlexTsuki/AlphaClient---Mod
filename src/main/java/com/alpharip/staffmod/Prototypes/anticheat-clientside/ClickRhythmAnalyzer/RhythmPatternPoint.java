package com.alpharip.staffmod.clickrhythmanalyzer;
/** One interval's relative deviation and median-based category. */
public final class RhythmPatternPoint {
 private final int intervalIndex;private final double durationMillis,relativeDeviation;private final RhythmPatternClass patternClass;
 public RhythmPatternPoint(int index,double duration,double deviation,RhythmPatternClass type){intervalIndex=index;durationMillis=duration;relativeDeviation=deviation;patternClass=type;}
 public int getIntervalIndex(){return intervalIndex;} public double getDurationMillis(){return durationMillis;} public double getRelativeDeviation(){return relativeDeviation;} public RhythmPatternClass getPatternClass(){return patternClass;}
}
