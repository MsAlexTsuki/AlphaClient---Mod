package com.alpharip.staffmod.SafePointPointer;
/** Coordinates the selected point, settings, and navigation snapshots. */
public final class SafePointPointerService {
 private final SafePointRepository repository; private final SafePointConfig config;
 public SafePointPointerService(SafePointRepository r,SafePointConfig c){if(r==null||c==null)throw new IllegalArgumentException("repository and config are required");repository=r;config=c;}
 public SafePointConfig getConfig(){return config;}
 public synchronized void setTarget(SafePoint p){repository.set(p);} public synchronized SafePoint getTarget(){return repository.get();} public synchronized void clearTarget(){repository.clear();}
 public synchronized SafePointSnapshot snapshot(PlayerPosition p){SafePoint t=repository.get();if(t==null||p==null||!config.isEnabled())return null;double b=SafePointNavigation.bearingDegrees(t,p.getX(),p.getZ(),p.getWorld());double d=SafePointNavigation.distance(t,p.getX(),p.getY(),p.getZ(),p.getWorld());double h=SafePointNavigation.horizontalDistance(t,p.getX(),p.getZ(),p.getWorld());return new SafePointSnapshot(t,b,d,h,SafePointNavigation.relativeBearing(b,p.getYaw()));}
}
