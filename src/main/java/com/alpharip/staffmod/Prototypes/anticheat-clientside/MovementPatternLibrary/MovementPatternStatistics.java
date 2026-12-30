package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable descriptive statistics over finite scalar observations. */
public final class MovementPatternStatistics {
 private final int count,uniqueCount;private final double sum,mean,min,max,median,variance,stddev;private final List<MovementPatternFrequency> frequencies;
 public MovementPatternStatistics(int count,int unique,double sum,double mean,double min,double max,double median,double variance,double stddev,List<MovementPatternFrequency> frequencies){
  this.count=count;uniqueCount=unique;this.sum=sum;this.mean=mean;this.min=min;this.max=max;this.median=median;this.variance=variance;this.stddev=stddev;this.frequencies=Collections.unmodifiableList(new ArrayList<MovementPatternFrequency>(frequencies));
 }
 public int getCount(){return count;}public int getUniqueCount(){return uniqueCount;}public double getSum(){return sum;}public double getMean(){return mean;}
 public double getMinimum(){return min;}public double getMaximum(){return max;}public double getMedian(){return median;}
 public double getPopulationVariance(){return variance;}public double getPopulationStandardDeviation(){return stddev;}public List<MovementPatternFrequency> getFrequencies(){return frequencies;}
}