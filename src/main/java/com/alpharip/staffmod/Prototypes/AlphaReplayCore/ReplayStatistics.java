package com.alpharip.staffmod.Prototypes.AlphaReplayCore;
public final class ReplayStatistics {
 private final int eventCount, markerCount; private final long durationMillis;
 public ReplayStatistics(ReplaySession s){if(s==null)throw new IllegalArgumentException("session");eventCount=s.getEvents().size();markerCount=s.getMarkers().size();durationMillis=s.getDurationMillis();}
 public int getEventCount(){return eventCount;} public int getMarkerCount(){return markerCount;} public long getDurationMillis(){return durationMillis;}
}
