package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
/** Compatibility facade preserving the original named-path and Point API. */
public class CameraPaths {
 public static final class Point {
  public final double x,y,z,yaw,pitch;public final long holdMillis;
  public Point(double x,double y,double z,double yaw,double pitch,long hold){CameraPathPoint p=new CameraPathPoint(x,y,z,yaw,pitch,Math.max(0,hold));this.x=p.getX();this.y=p.getY();this.z=p.getZ();this.yaw=p.getYaw();this.pitch=p.getPitch();this.holdMillis=p.getHoldMillis();}
  private CameraPathPoint model(){return new CameraPathPoint(x,y,z,yaw,pitch,holdMillis);}
  private static Point from(CameraPathPoint p){return new Point(p.getX(),p.getY(),p.getZ(),p.getYaw(),p.getPitch(),p.getHoldMillis());}
 }
 private final Map<String,CameraPath> paths=new LinkedHashMap<String,CameraPath>();
 public synchronized void addPoint(String name,Point point){if(name==null||name.trim().isEmpty()||point==null)throw new IllegalArgumentException("Path name and point required.");String key=name.trim();CameraPath p=paths.get(key);if(p==null){p=new CameraPath(key,key);paths.put(key,p);}p.addPoint(point.model());}
 public synchronized List<Point> getPoints(String name){CameraPath p=paths.get(name);if(p==null)return Collections.emptyList();List<Point> r=new ArrayList<Point>();for(CameraPathPoint v:p.getPoints())r.add(Point.from(v));return Collections.unmodifiableList(r);}
 public synchronized Set<String> getNames(){return Collections.unmodifiableSet(new LinkedHashSet<String>(paths.keySet()));}
 public synchronized boolean remove(String name){return paths.remove(name)!=null;}
 public synchronized void clearPoints(String name){CameraPath p=paths.get(name);if(p!=null)p.clearPoints();}
}