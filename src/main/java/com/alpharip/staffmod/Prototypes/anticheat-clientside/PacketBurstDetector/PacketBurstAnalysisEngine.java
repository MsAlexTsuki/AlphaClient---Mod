package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Computes descriptive counts and strict threshold comparisons in source order. */
public final class PacketBurstAnalysisEngine {
 public PacketBurstAnalysisResult analyze(PacketBurstSnapshot snapshot,PacketBurstSettings settings,PacketBurstValidation validation){
 List<Integer> sorted=new ArrayList<Integer>(snapshot.getCounts());Collections.sort(sorted);List<PacketBurstWindowResult> results=new ArrayList<PacketBurstWindowResult>();long total=0;int exceed=0,min=sorted.isEmpty()?0:sorted.get(0),max=sorted.isEmpty()?0:sorted.get(sorted.size()-1);
 for(int i=0;i<snapshot.size();i++){int count=snapshot.getCounts().get(i);total+=count;PacketBurstWindowResult r=new PacketBurstWindowResult(i,count,settings.getThreshold());results.add(r);if(r.exceedsThreshold())exceed++;}
 int n=sorted.size();double avg=n==0?0:(double)total/n;double median=n==0?0:(n%2==1?sorted.get(n/2):(sorted.get(n/2-1)+sorted.get(n/2))/2.0D);double p90=n==0?0:sorted.get((int)Math.ceil(.90D*n)-1);
 PacketBurstStatistics stats=new PacketBurstStatistics(n,exceed,n-exceed,min,max,total,settings.isIncludeDistribution()?avg:0,settings.isIncludeDistribution()?median:0,settings.isIncludeDistribution()?p90:0);
 return new PacketBurstAnalysisResult(validation,stats,results);
 }
}