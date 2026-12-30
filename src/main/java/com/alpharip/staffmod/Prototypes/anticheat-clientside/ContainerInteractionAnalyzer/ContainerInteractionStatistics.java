package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
public final class ContainerInteractionStatistics {
 private final int totalActions,matchedActions,uniqueContainers,uniqueActionTypes,uniqueSlots,slotChanges,repeatedSlotActions,rapidIntervals,burstCount,maximumBurstActions;
 private final long firstTimestamp,lastTimestamp,averageIntervalMillis;
 public ContainerInteractionStatistics(List<ContainerInteractionAnalyzer.Action> all,List<ContainerInteractionAnalyzer.Action> selected,ContainerInteractionSettings settings){
  totalActions=all==null?0:all.size();matchedActions=selected.size();Set<String>containers=new HashSet<String>(),types=new HashSet<String>();Set<Integer>slots=new HashSet<Integer>();
  int changes=0,repeats=0,rapid=0,bursts=0,maxBurst=0,currentBurst=0;long first=-1,last=-1,intervalTotal=0;int intervals=0;ContainerInteractionAnalyzer.Action previous=null;
  for(ContainerInteractionAnalyzer.Action a:selected){
   containers.add(a.getContainerType().toLowerCase(Locale.ROOT));types.add(a.getActionType().toLowerCase(Locale.ROOT));slots.add(a.getSlot());
   long timestamp=a.getTimestampMillis();if(first<0)first=timestamp;last=timestamp;
   if(previous!=null){long delta=timestamp-previous.getTimestampMillis();if(delta>=0){intervalTotal+=delta;intervals++;
    if(previous.getContainerType().equalsIgnoreCase(a.getContainerType())){if(previous.getSlot()!=a.getSlot())changes++;else repeats++;
     if(delta<=settings.getRapidIntervalMillis()){rapid++;currentBurst++;}else{if(currentBurst>0){bursts++;maxBurst=Math.max(maxBurst,currentBurst+1);}currentBurst=0;}
    }else if(currentBurst>0){bursts++;maxBurst=Math.max(maxBurst,currentBurst+1);currentBurst=0;}
   }}previous=a;
  }
  if(currentBurst>0){bursts++;maxBurst=Math.max(maxBurst,currentBurst+1);}
  uniqueContainers=containers.size();uniqueActionTypes=types.size();uniqueSlots=slots.size();slotChanges=changes;repeatedSlotActions=repeats;rapidIntervals=rapid;burstCount=bursts;maximumBurstActions=maxBurst;firstTimestamp=first;lastTimestamp=last;averageIntervalMillis=intervals==0?0:intervalTotal/intervals;
 }
 public int getTotalActions(){return totalActions;}public int getMatchedActions(){return matchedActions;}public int getUniqueContainers(){return uniqueContainers;}public int getUniqueActionTypes(){return uniqueActionTypes;}public int getUniqueSlots(){return uniqueSlots;}public int getSlotChanges(){return slotChanges;}public int getRepeatedSlotActions(){return repeatedSlotActions;}public int getRapidIntervals(){return rapidIntervals;}public int getBurstCount(){return burstCount;}public int getMaximumBurstActions(){return maximumBurstActions;}public long getFirstTimestamp(){return firstTimestamp;}public long getLastTimestamp(){return lastTimestamp;}public long getAverageIntervalMillis(){return averageIntervalMillis;}public long getObservedDurationMillis(){return firstTimestamp<0?0:Math.max(0,lastTimestamp-firstTimestamp);}
}