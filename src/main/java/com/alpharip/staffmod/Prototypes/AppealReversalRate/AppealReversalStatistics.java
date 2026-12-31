package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalStatistics {
 private final int total,reversed;private final double rate;
 public AppealReversalStatistics(int total,int reversed){this.total=total;this.reversed=reversed;rate=total==0?0.0:100.0*reversed/total;}
 public int getTotal(){return total;}public int getReversed(){return reversed;}public int getNotReversed(){return total-reversed;}
 public double getRatePercent(){return rate;}public boolean hasData(){return total>0;}
}