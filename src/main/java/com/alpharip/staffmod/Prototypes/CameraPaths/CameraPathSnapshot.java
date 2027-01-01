package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathSnapshot {
 private final List<CameraPath> paths;private final CameraPathPlaybackSnapshot playback;
 public CameraPathSnapshot(List<CameraPath> paths,CameraPathPlaybackSnapshot playback){List<CameraPath> c=new ArrayList<CameraPath>();if(paths!=null)for(CameraPath p:paths)c.add(p.copy());this.paths=Collections.unmodifiableList(c);this.playback=playback;}
 public List<CameraPath> getPaths(){return paths;}public CameraPathPlaybackSnapshot getPlayback(){return playback;}
}