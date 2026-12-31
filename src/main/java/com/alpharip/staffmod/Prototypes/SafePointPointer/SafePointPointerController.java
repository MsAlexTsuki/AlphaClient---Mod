package com.alpharip.staffmod.SafePointPointer;
import java.io.File; import java.io.IOException;
/** UI-facing operations; player data must be supplied by a client adapter. */
public final class SafePointPointerController {
 private final SafePointPointerService service; private final PlayerPositionSource source; private final SafePointStorage storage;
 public SafePointPointerController(SafePointPointerService s,PlayerPositionSource p,SafePointStorage st){if(s==null||p==null||st==null)throw new IllegalArgumentException("controller dependencies are required");service=s;source=p;storage=st;}
 public boolean setCurrentPositionAsTarget(){PlayerPosition p=source.getCurrentPosition();if(p==null)return false;service.setTarget(new SafePoint(p.getWorld(),(int)Math.floor(p.getX()),(int)Math.floor(p.getY()),(int)Math.floor(p.getZ())));return true;}
 public void clearTarget(){service.clearTarget();} public SafePoint getTarget(){return service.getTarget();}
 public SafePointSnapshot getSnapshot(){return service.snapshot(source.getCurrentPosition());} public SafePointConfig getConfig(){return service.getConfig();}
 public void save(File f)throws IOException{storage.save(f,service.getTarget());}
 public boolean load(File f)throws IOException{SafePoint p=storage.load(f);if(p==null)return false;service.setTarget(p);return true;}
 public void deleteSavedPoint(File f)throws IOException{storage.delete(f);}
}
