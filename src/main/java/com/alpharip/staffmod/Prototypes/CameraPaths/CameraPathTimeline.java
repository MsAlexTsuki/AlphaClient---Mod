package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathTimeline {
 private final List<CameraPathTimelineEntry> entries;private final long duration;
 public CameraPathTimeline(CameraPath p,CameraPathSettings s){
  if(p==null||s==null||p.getPointCount()<2)throw new IllegalArgumentException("A path with two points and settings is required.");
  List<CameraPathTimelineEntry> out=new ArrayList<CameraPathTimelineEntry>();long cursor=0;List<CameraPathPoint> pts=p.getPoints();
  for(int i=0;i<pts.size()-1;i++){long move=Math.max(s.getMinimumSegmentMillis(),(long)Math.ceil(pts.get(i).distanceTo(pts.get(i+1))/s.getUnitsPerSecond()*1000));
   long hold=pts.get(i).getHoldMillis();out.add(new CameraPathTimelineEntry(i,cursor,move,hold));cursor=add(cursor,add(move,hold));}
  cursor=add(cursor,pts.get(pts.size()-1).getHoldMillis());entries=Collections.unmodifiableList(out);duration=cursor;
 }
 public List<CameraPathTimelineEntry> getEntries(){return entries;}public long getDurationMillis(){return duration;}
 private static long add(long a,long b){if(Long.MAX_VALUE-a<b)throw new IllegalArgumentException("Timeline duration overflow.");return a+b;}
}