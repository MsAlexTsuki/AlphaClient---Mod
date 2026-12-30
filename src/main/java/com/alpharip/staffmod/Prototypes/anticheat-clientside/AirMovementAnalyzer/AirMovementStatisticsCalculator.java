package com.alpharip.staffmod.airmovementanalyzer;

import java.util.List;

public final class AirMovementStatisticsCalculator {
    public AirMovementStatistics calculate(List<AirMovementObservation> observations){if(observations==null||observations.isEmpty())return new AirMovementStatistics(0,0,0,0,0,false);double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;int n=0;for(AirMovementObservation o:observations){if(o==null)continue;double v=o.getValue();sum+=v;min=Math.min(min,v);max=Math.max(max,v);n++;}if(n==0)return new AirMovementStatistics(0,0,0,0,0,false);double avg=sum/n,var=0;for(AirMovementObservation o:observations)if(o!=null){double d=o.getValue()-avg;var+=d*d;}return new AirMovementStatistics(n,avg,min,max,var/n,true);}
}
