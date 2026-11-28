package com.alpharip.staffmod.SafePointPointer;
/** Compatibility facade preserving the original idea API and coordinate semantics. */
public final class SafePointPointer {
 public static final String NAME="Safe Point Pointer",CATEGORY="KitMap",STATUS="NEW",REQUIRED_ACCESS="Unconfirmed";
 public static final class Point {public final String world;public final int x,y,z;public Point(String world,int x,int y,int z){SafePoint p=new SafePoint(world,x,y,z);this.world=p.getWorld();this.x=p.getX();this.y=p.getY();this.z=p.getZ();}}
 private final InMemorySafePointRepository repository=new InMemorySafePointRepository();
 private final SafePointPointerService service=new SafePointPointerService(repository,new SafePointConfig());
 public synchronized void setTarget(Point p){if(p==null)throw new IllegalArgumentException("point is required");service.setTarget(new SafePoint(p.world,p.x,p.y,p.z));}
 public synchronized Point getTarget(){SafePoint p=service.getTarget();return p==null?null:new Point(p.getWorld(),p.getX(),p.getY(),p.getZ());}
 public synchronized void clear(){service.clearTarget();}
 public synchronized double bearingDegrees(double x,double z,String world){return SafePointNavigation.bearingDegrees(service.getTarget(),x,z,world);}
 public synchronized double distance(double x,double y,double z,String world){return SafePointNavigation.distance(service.getTarget(),x,y,z,world);}
}
