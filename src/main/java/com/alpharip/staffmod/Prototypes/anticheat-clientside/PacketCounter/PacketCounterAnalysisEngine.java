package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.ArrayList;import java.util.List;import java.util.Map;
/** Computes ordered entry views and simple descriptive string-length metrics. */
public final class PacketCounterAnalysisEngine {
 public PacketCounterAnalysisResult analyze(PacketCounterSnapshot snapshot,PacketCounterSettings settings,PacketCounterValidation validation){List<PacketCounterEntry> views=new ArrayList<PacketCounterEntry>();int empty=0,nonEmpty=0,keyChars=0,valueChars=0,max=0,index=0;
 for(Map.Entry<String,String> e:snapshot.getEntries().entrySet()){String value=e.getValue();views.add(new PacketCounterEntry(index++,e.getKey(),value));keyChars+=e.getKey().length();if(value.isEmpty())empty++;else nonEmpty++;if(settings.isIncludeValueLengths()){valueChars+=value.length();max=Math.max(max,value.length());}}
 double avg=settings.isIncludeValueLengths()&&!views.isEmpty()?(double)valueChars/views.size():0.0D;
 PacketCounterStatistics stats=new PacketCounterStatistics(views.size(),empty,nonEmpty,keyChars,settings.isIncludeValueLengths()?valueChars:0,settings.isIncludeValueLengths()?max:0,avg);
 return new PacketCounterAnalysisResult(validation,stats,views);}
}