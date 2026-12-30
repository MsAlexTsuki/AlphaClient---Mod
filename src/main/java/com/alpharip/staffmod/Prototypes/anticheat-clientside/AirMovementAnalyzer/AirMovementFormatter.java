package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementFormatter {
    public String format(AirMovementStatistics s){if(s==null||!s.isAvailable())return "No observations available.";return "count="+s.getCount()+", average="+s.getAverage()+", min="+s.getMin()+", max="+s.getMax()+", standardDeviation="+s.getStandardDeviation();}
    public String format(AirMovementAnalysisSnapshot s){return s==null?"No analysis snapshot.":format(s.getStatistics())+", trend="+s.getTrend().name();}
}
