package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathService {
 private final CameraPathRegistry registry;private final CameraPathSettings settings;private final CameraPathStore store;
 private final CameraPathValidator validator=new CameraPathValidator();private final CameraPathPlaybackController playback=new CameraPathPlaybackController();
 public CameraPathService(CameraPathRegistry r,CameraPathSettings s,CameraPathStore store){if(r==null||s==null||store==null)throw new IllegalArgumentException("Dependencies required.");registry=r;settings=s;this.store=store;}
 public synchronized CameraPathResult create(String name){if(registry.size()>=settings.getMaximumPaths())return result(false,CameraPathResultCode.PATH_LIMIT_REACHED,"Path limit reached.",null);
  CameraPath p=new CameraPath(name);registry.add(p);return result(true,CameraPathResultCode.SUCCESS,"Path created.",p);}
 public synchronized CameraPathResult addPoint(String id,CameraPathPoint point){CameraPath p=registry.get(id);if(p==null)return result(false,CameraPathResultCode.PATH_NOT_FOUND,"Path not found.",null);
  if(p.getPointCount()>=settings.getMaximumPoints())return result(false,CameraPathResultCode.POINT_LIMIT_REACHED,"Point limit reached.",p);
  p.addPoint(point);registry.update(p);return result(true,CameraPathResultCode.SUCCESS,"Point added.",p);}
 public synchronized CameraPathResult remove(String id){CameraPath p=registry.get(id);if(p==null)return result(false,CameraPathResultCode.PATH_NOT_FOUND,"Path not found.",null);registry.remove(id);store.delete(id);return result(true,CameraPathResultCode.SUCCESS,"Path removed.",p);}
 public synchronized CameraPathResult save(String id){CameraPath p=registry.get(id);if(p==null)return result(false,CameraPathResultCode.PATH_NOT_FOUND,"Path not found.",null);
  CameraPathValidation v=validator.validate(p,settings);if(!v.isValid())return result(false,CameraPathResultCode.INVALID_PATH,v.getIssues().toString(),p);store.save(p);return result(true,CameraPathResultCode.SUCCESS,"Path saved.",p);}
 public synchronized CameraPathResult load(String id){CameraPath p=store.find(id);if(p==null)return result(false,CameraPathResultCode.PATH_NOT_FOUND,"Stored path not found.",null);
  if(registry.size()>=settings.getMaximumPaths()&&registry.get(id)==null)return result(false,CameraPathResultCode.PATH_LIMIT_REACHED,"Path limit reached.",null);registry.remove(id);registry.add(p);return result(true,CameraPathResultCode.SUCCESS,"Path loaded.",p);}
 public synchronized CameraPathResult startPlayback(String id){CameraPath p=registry.get(id);if(p==null)return result(false,CameraPathResultCode.PATH_NOT_FOUND,"Path not found.",null);
  CameraPathValidation v=validator.validate(p,settings);if(!v.isValid())return result(false,CameraPathResultCode.INVALID_PATH,v.getIssues().toString(),p);playback.load(p,settings);playback.play();return result(true,CameraPathResultCode.SUCCESS,"Playback started.",p);}
 public synchronized CameraPathPlaybackSnapshot advance(long elapsed){return playback.advance(elapsed,settings);}
 public synchronized CameraPathPlaybackSnapshot playbackSnapshot(){return playback.snapshot(settings);}
 public synchronized void pause(){playback.pause();}public synchronized void stop(){playback.stop();}
 public synchronized List<CameraPath> getPaths(){return registry.list();}
 public synchronized CameraPathSnapshot snapshot(){CameraPathPlaybackSnapshot p=null;try{p=playback.snapshot(settings);}catch(IllegalStateException ignored){}return new CameraPathSnapshot(registry.list(),p);}
 private CameraPathResult result(boolean ok,CameraPathResultCode c,String m,CameraPath p){return new CameraPathResult(ok,c,m,p);}
}