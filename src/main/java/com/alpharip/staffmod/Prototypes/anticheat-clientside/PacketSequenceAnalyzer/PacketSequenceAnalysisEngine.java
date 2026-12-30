package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Builds ordered entry views and exact, case-sensitive label frequencies. */
public final class PacketSequenceAnalysisEngine {
 public PacketSequenceAnalysisResult analyze(PacketSequenceSnapshot snapshot,PacketSequenceSettings settings,PacketSequenceValidation validation){List<PacketSequenceEntry> entries=new ArrayList<PacketSequenceEntry>();Map<String,Integer> counts=new LinkedHashMap<String,Integer>();int i=0;String most=null;int highest=0;
 for(String value:snapshot.getObservations()){entries.add(new PacketSequenceEntry(i++,value));Integer old=counts.get(value);int count=old==null?1:old.intValue()+1;counts.put(value,Integer.valueOf(count));if(count>highest){highest=count;most=value;}}
 Map<String,Integer> reported=settings.isIncludeFrequencyTable()?counts:new LinkedHashMap<String,Integer>();PacketSequenceStatistics stats=new PacketSequenceStatistics(i,counts.size(),most,highest);return new PacketSequenceAnalysisResult(validation,stats,entries,reported);}
}