package com.alpharip.staffmod.clickrhythmanalyzer;
/** Descriptive early-versus-late window comparison. */
public final class RhythmTrend {
 public enum Direction { INSUFFICIENT_DATA, STABLE, SLOWING, SPEEDING }
 private final Direction direction;private final double earlyMeanMillis,lateMeanMillis,differenceMillis;
 public RhythmTrend(Direction direction,double early,double late){this.direction=direction;earlyMeanMillis=early;lateMeanMillis=late;differenceMillis=late-early;}
 public Direction getDirection(){return direction;} public double getEarlyMeanMillis(){return earlyMeanMillis;} public double getLateMeanMillis(){return lateMeanMillis;} public double getDifferenceMillis(){return differenceMillis;}
}
