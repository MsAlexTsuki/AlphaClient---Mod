package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Immutable summary of counts and strict-threshold exceedances. */
public final class PacketBurstStatistics {
 private final int windows,exceedances,atOrBelow,minimum,maximum;private final long total;private final double average,median,p90;
 public PacketBurstStatistics(int windows,int exceedances,int atOrBelow,int minimum,int maximum,long total,double average,double median,double p90){this.windows=windows;this.exceedances=exceedances;this.atOrBelow=atOrBelow;this.minimum=minimum;this.maximum=maximum;this.total=total;this.average=average;this.median=median;this.p90=p90;}
 public int getWindows(){return windows;}public int getExceedances(){return exceedances;}public int getAtOrBelow(){return atOrBelow;}public int getMinimum(){return minimum;}public int getMaximum(){return maximum;}public long getTotal(){return total;}public double getAverage(){return average;}public double getMedian(){return median;}public double getP90(){return p90;}
 public double getExceedanceRate(){return windows==0?0.0D:(double)exceedances/windows;}
}