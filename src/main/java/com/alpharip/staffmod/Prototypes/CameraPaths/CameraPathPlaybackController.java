package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathPlaybackController {
 private final CameraPathInterpolator interpolator=new CameraPathInterpolator();private CameraPath path;private CameraPathTimeline timeline;
 private CameraPathPlaybackState state=CameraPathPlaybackState.STOPPED;private long position;
 public synchronized void load(CameraPath p,CameraPathSettings s){if(p==null)throw new IllegalArgumentException("Path required.");path=p.copy();timeline=new CameraPathTimeline(path,s);position=0;state=CameraPathPlaybackState.STOPPED;}
 public synchronized void play(){requireLoaded();if(state==CameraPathPlaybackState.COMPLETED)position=0;state=CameraPathPlaybackState.PLAYING;}
 public synchronized void pause(){if(state==CameraPathPlaybackState.PLAYING)state=CameraPathPlaybackState.PAUSED;}
 public synchronized void stop(){if(path!=null){position=0;state=CameraPathPlaybackState.STOPPED;}}
 public synchronized void seek(long value){requireLoaded();position=Math.max(0,Math.min(timeline.getDurationMillis(),value));if(position>=timeline.getDurationMillis())state=CameraPathPlaybackState.COMPLETED;else if(state==CameraPathPlaybackState.COMPLETED)state=CameraPathPlaybackState.PAUSED;}
 public synchronized CameraPathPlaybackSnapshot advance(long elapsed,CameraPathSettings s){requireLoaded();if(elapsed<0)throw new IllegalArgumentException("Elapsed time cannot be negative.");
  if(state==CameraPathPlaybackState.PLAYING){position=elapsed>timeline.getDurationMillis()-position?timeline.getDurationMillis():position+elapsed;if(position>=timeline.getDurationMillis())state=CameraPathPlaybackState.COMPLETED;}return snapshot(s);}
 public synchronized CameraPathPlaybackSnapshot snapshot(CameraPathSettings s){requireLoaded();return new CameraPathPlaybackSnapshot(state,position,timeline.getDurationMillis(),evaluate(s));}
 private CameraPathSample evaluate(CameraPathSettings s){
  List<CameraPathPoint> pts=path.getPoints();List<CameraPathTimelineEntry> es=timeline.getEntries();
  if(position>=timeline.getDurationMillis())return at(pts.get(pts.size()-1),pts.size()-2);
  for(CameraPathTimelineEntry e:es){long end=e.getStart()+e.getMovement();
   if(position<=end){double t=(double)(position-e.getStart())/e.getMovement();return interpolator.interpolate(pts.get(e.getSegment()),pts.get(e.getSegment()+1),t,e.getSegment(),position,s.isSmooth()?CameraPathInterpolation.SMOOTH_STEP:CameraPathInterpolation.LINEAR);}
   if(position<=e.getEnd())return at(pts.get(e.getSegment()+1),e.getSegment());
  }return at(pts.get(pts.size()-1),pts.size()-2);
 }
 private CameraPathSample at(CameraPathPoint p,int i){return new CameraPathSample(p.getX(),p.getY(),p.getZ(),p.getYaw(),p.getPitch(),i,position);}
 private void requireLoaded(){if(path==null||timeline==null)throw new IllegalStateException("No path loaded.");}
}