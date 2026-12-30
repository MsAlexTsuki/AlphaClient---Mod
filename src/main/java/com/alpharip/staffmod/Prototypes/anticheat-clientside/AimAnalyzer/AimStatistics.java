package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.List;

/** Descriptive statistics for calculated angular-speed values. */
public final class AimStatistics {
    private final int count;
    private final double minimum, maximum, mean, standardDeviation;
    private AimStatistics(int count, double minimum, double maximum, double mean, double standardDeviation) {
        this.count=count; this.minimum=minimum; this.maximum=maximum; this.mean=mean; this.standardDeviation=standardDeviation;
    }
    public static AimStatistics calculate(List<AimRotationDelta> deltas) {
        if (deltas == null || deltas.isEmpty()) return new AimStatistics(0, 0, 0, 0, 0);
        double min=Double.POSITIVE_INFINITY, max=Double.NEGATIVE_INFINITY, sum=0;
        for (AimRotationDelta d : deltas) {
            double v=d.getAngularSpeed(); min=Math.min(min,v); max=Math.max(max,v); sum+=v;
        }
        double mean=sum/deltas.size(), squared=0;
        for (AimRotationDelta d : deltas) { double diff=d.getAngularSpeed()-mean; squared+=diff*diff; }
        double deviation=deltas.size()>1 ? Math.sqrt(squared/(deltas.size()-1)) : 0.0D;
        return new AimStatistics(deltas.size(),min,max,mean,deviation);
    }
    public int getCount(){return count;} public double getMinimum(){return minimum;}
    public double getMaximum(){return maximum;} public double getMean(){return mean;}
    public double getStandardDeviation(){return standardDeviation;}
}