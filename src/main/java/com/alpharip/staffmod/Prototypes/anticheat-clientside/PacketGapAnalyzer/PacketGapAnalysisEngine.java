package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Builds ordered observations and character-length/duplicate summaries; no timing units are assumed. */
public final class PacketGapAnalysisEngine {
 public PacketGapAnalysisResult analyze(PacketGapSnapshot snapshot,PacketGapSettings settings,PacketGapValidation validation){List<PacketGapObservation> out=new ArrayList<PacketGapObservation>();List<PacketGapDuplicate> duplicates=new ArrayList<PacketGapDuplicate>();Map<String,Integer> first=new LinkedHashMap<String,Integer>();int total=0,min=Integer.MAX_VALUE,max=0,i=0;
 for(String value:snapshot.getObservations()){out.add(new PacketGapObservation(i,value));int len=value.length();total+=len;min=Math.min(min,len);max=Math.max(max,len);if(settings.isDetectDuplicates()){Integer prior=first.get(value);if(prior==null)first.put(value,i);else duplicates.add(new PacketGapDuplicate(value,prior,i));}i++;}
 int unique=first.size();if(!settings.isDetectDuplicates()){java.util.LinkedHashSet<String> set=new java.util.LinkedHashSet<String>(snapshot.getObservations());unique=set.size();}
 PacketGapStatistics stats=new PacketGapStatistics(i,unique,i-unique,total,i==0?0:min,max,i==0?0.0D:(double)total/i);
 return new PacketGapAnalysisResult(validation,stats,out,duplicates);}
}