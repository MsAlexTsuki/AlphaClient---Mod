package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalTrend {
 public enum Direction { INSUFFICIENT_DATA, STABLE, INCREASING, DECREASING }
 private final Direction direction; private final double firstMeanMillis,secondMeanMillis;
 public ClickIntervalTrend(Direction direction,double first,double second){this.direction=direction;this.firstMeanMillis=first;this.secondMeanMillis=second;}
 public Direction getDirection(){return direction;} public double getFirstMeanMillis(){return firstMeanMillis;} public double getSecondMeanMillis(){return secondMeanMillis;} public double getDifferenceMillis(){return secondMeanMillis-firstMeanMillis;}
}