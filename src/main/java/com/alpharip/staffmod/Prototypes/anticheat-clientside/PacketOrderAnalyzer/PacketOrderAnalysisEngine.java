package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.math.BigInteger;import java.util.ArrayList;import java.util.List;
/** Evaluates adjacent order exactly as the original strict-decrease check does. */
public final class PacketOrderAnalysisEngine {
 public PacketOrderAnalysisResult analyze(PacketOrderSnapshot snapshot,PacketOrderSettings settings,PacketOrderValidation validation){List<PacketOrderTransition> transitions=new ArrayList<PacketOrderTransition>();int inc=0,eq=0,dec=0;Long min=null,max=null;BigInteger total=BigInteger.ZERO;List<Long> values=snapshot.getSequenceNumbers();
 for(int i=0;i<values.size();i++){long v=values.get(i).longValue();if(min==null||v<min.longValue())min=Long.valueOf(v);if(max==null||v>max.longValue())max=Long.valueOf(v);if(i>0){long previous=values.get(i-1).longValue();PacketOrderTransition tr=new PacketOrderTransition(i-1,i,previous,v);if(settings.isIncludeAdjacentDeltas())transitions.add(tr);if(tr.isIncreasing())inc++;else if(tr.isEqual())eq++;else dec++;total=total.add(tr.getDelta());}}
 PacketOrderStatistics stats=new PacketOrderStatistics(values.size(),inc,eq,dec,min,max,total);return new PacketOrderAnalysisResult(validation,stats,transitions,dec==0);}
}