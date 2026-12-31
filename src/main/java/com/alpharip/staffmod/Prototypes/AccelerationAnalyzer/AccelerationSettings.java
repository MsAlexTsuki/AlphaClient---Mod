package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationSettings {
 private boolean enabled=true,requireMonotonicTimestamps=true;private int maxSamples=10000,windowSize=100;private double suddenChangeThreshold=Double.POSITIVE_INFINITY;
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized boolean isRequireMonotonicTimestamps(){return requireMonotonicTimestamps;}public synchronized void setRequireMonotonicTimestamps(boolean v){requireMonotonicTimestamps=v;}
 public synchronized int getMaxSamples(){return maxSamples;}public synchronized int getWindowSize(){return windowSize;}public synchronized double getSuddenChangeThreshold(){return suddenChangeThreshold;}
 public synchronized void configure(int max,int window,double threshold){
  if(max<1||max>1000000||window<2||window>max||Double.isNaN(threshold)||threshold<=0)throw new IllegalArgumentException("Invalid analyzer settings");
  maxSamples=max;windowSize=window;suddenChangeThreshold=threshold;
 }
}
