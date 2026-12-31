package com.alpharip.staffmod.detectioncenter.core;
import java.util.*;
/** Immutable cross-feature summary of the Detection Center event stream. */
public final class DetectionCenterWorkspaceSnapshot {
 private final int eventCount; private final long firstTimestamp,lastTimestamp;
 private final Map<String,Integer> byModule,byType;
 public DetectionCenterWorkspaceSnapshot(List<DetectionCenterEvent> events){
  List<DetectionCenterEvent> values=events==null?Collections.<DetectionCenterEvent>emptyList():events;
  Map<String,Integer> modules=new LinkedHashMap<String,Integer>(),types=new LinkedHashMap<String,Integer>();long first=Long.MAX_VALUE,last=Long.MIN_VALUE;
  for(DetectionCenterEvent e:values){if(e==null)continue;increment(modules,e.getModuleId());increment(types,e.getType());first=Math.min(first,e.getTimestampMillis());last=Math.max(last,e.getTimestampMillis());}
  eventCount=values.size();firstTimestamp=eventCount==0?-1L:first;lastTimestamp=eventCount==0?-1L:last;byModule=Collections.unmodifiableMap(modules);byType=Collections.unmodifiableMap(types);
 }
 private void increment(Map<String,Integer> map,String key){Integer n=map.get(key);map.put(key,n==null?1:n+1);}
 public int getEventCount(){return eventCount;} public long getFirstTimestamp(){return firstTimestamp;} public long getLastTimestamp(){return lastTimestamp;}
 public Map<String,Integer> getCountsByModule(){return byModule;} public Map<String,Integer> getCountsByType(){return byType;}
}