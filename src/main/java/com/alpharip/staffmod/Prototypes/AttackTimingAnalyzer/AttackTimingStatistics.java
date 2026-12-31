package com.alpharip.staffmod.attacktiminganalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class AttackTimingStatistics {
    private final int count;
    private final double mean,median,min,max,populationStdDev,meanAbsoluteDeviation;
    private AttackTimingStatistics(int n,double mean,double median,double min,double max,double sd,double mad){
        count=n;this.mean=mean;this.median=median;this.min=min;this.max=max;populationStdDev=sd;meanAbsoluteDeviation=mad;
    }
    public static AttackTimingStatistics calculate(List<AttackTimingSample> input){
        if(input==null||input.isEmpty())return new AttackTimingStatistics(0,0,0,0,0,0,0);
        List<Long> values=new ArrayList<Long>();double sum=0;
        for(AttackTimingSample s:input){values.add(s.getValue());sum+=s.getValue();}
        Collections.sort(values);int n=values.size();double mean=sum/n,sq=0,abs=0;
        for(Long v:values){double d=v.doubleValue()-mean;sq+=d*d;abs+=Math.abs(d);}
        double median=n%2==1?values.get(n/2).doubleValue():(values.get(n/2-1).doubleValue()+values.get(n/2).doubleValue())/2.0;
        return new AttackTimingStatistics(n,mean,median,values.get(0),values.get(n-1),Math.sqrt(sq/n),abs/n);
    }
    public int getCount(){return count;} public double getMean(){return mean;} public double getMedian(){return median;}
    public double getMin(){return min;} public double getMax(){return max;}
    public double getPopulationStdDev(){return populationStdDev;}
    public double getMeanAbsoluteDeviation(){return meanAbsoluteDeviation;}
}
