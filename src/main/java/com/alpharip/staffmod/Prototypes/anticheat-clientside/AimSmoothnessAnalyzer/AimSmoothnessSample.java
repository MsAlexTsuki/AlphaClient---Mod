package com.alpharip.staffmod.aimsmoothnessanalyzer;
public final class AimSmoothnessSample {private final long index,timestamp;private final double value;
 public AimSmoothnessSample(long i,long t,double v){index=i;timestamp=t;value=v;}
 public long getIndex(){return index;}public long getTimestamp(){return timestamp;}public double getValue(){return value;}}