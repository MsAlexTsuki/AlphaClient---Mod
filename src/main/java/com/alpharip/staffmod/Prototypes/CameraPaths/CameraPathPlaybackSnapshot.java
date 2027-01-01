package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathPlaybackSnapshot {
 private final CameraPathPlaybackState state;private final long position,duration;private final CameraPathSample sample;
 public CameraPathPlaybackSnapshot(CameraPathPlaybackState s,long p,long d,CameraPathSample v){state=s;position=p;duration=d;sample=v;}
 public CameraPathPlaybackState getState(){return state;}public long getPositionMillis(){return position;}public long getDurationMillis(){return duration;}public CameraPathSample getSample(){return sample;}
}