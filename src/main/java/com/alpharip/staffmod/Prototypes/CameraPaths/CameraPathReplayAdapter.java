package com.alpharip.staffmod.Prototypes.CameraPaths;

import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayEvent;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayEventType;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayMarker;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplaySession;
/** Exports keyframes into the existing replay session as custom events and markers. */
public final class CameraPathReplayAdapter {
 public int appendToReplay(CameraPath path,ReplaySession replay,long offset){
  if(path==null||replay==null||offset<0)throw new IllegalArgumentException("Path, replay, and valid offset required.");
  if(path.getPointCount()<2)throw new IllegalArgumentException("At least two points required.");
  int sequence=0;long time=offset;
  for(CameraPathPoint p:path.getPoints()){
   String payload=p.getX()+","+p.getY()+","+p.getZ()+","+p.getYaw()+","+p.getPitch()+","+p.getHoldMillis();
   replay.addEvent(new ReplayEvent(sequence,time,ReplayEventType.CUSTOM,"camera-path:"+path.getId(),payload));
   replay.addMarker(new ReplayMarker(path.getId()+"-camera-"+sequence,time,"Camera path "+path.getName(),"Camera keyframe "+sequence));
   if(Long.MAX_VALUE-time<p.getHoldMillis())throw new IllegalArgumentException("Replay timestamp overflow.");
   time+=p.getHoldMillis();sequence++;
  }return sequence;
 }
}