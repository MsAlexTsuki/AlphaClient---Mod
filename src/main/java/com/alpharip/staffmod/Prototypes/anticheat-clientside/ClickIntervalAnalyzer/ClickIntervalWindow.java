package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalWindow {
 private final int firstIntervalIndex,intervalCount; private final double meanMillis;
 public ClickIntervalWindow(int first,int count,double mean){this.firstIntervalIndex=first;this.intervalCount=count;this.meanMillis=mean;}
 public int getFirstIntervalIndex(){return firstIntervalIndex;} public int getIntervalCount(){return intervalCount;} public double getMeanMillis(){return meanMillis;}
}