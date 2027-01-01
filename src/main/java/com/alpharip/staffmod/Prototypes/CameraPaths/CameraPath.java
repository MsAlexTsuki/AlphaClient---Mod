package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPath {
 private final String id;private String name;private final List<CameraPathPoint> points=new ArrayList<CameraPathPoint>();private long revision;
 public CameraPath(String name){this(UUID.randomUUID().toString(),name);}
 public CameraPath(String id,String name){if(blank(id)||blank(name))throw new IllegalArgumentException("Path ID and name required.");this.id=id.trim();this.name=name.trim();}
 public synchronized void rename(String value){if(blank(value))throw new IllegalArgumentException("Name required.");name=value.trim();revision++;}
 public synchronized void addPoint(CameraPathPoint p){if(p==null)throw new IllegalArgumentException("Point required.");points.add(p);revision++;}
 public synchronized boolean setPoint(int i,CameraPathPoint p){if(i<0||i>=points.size()||p==null)return false;points.set(i,p);revision++;return true;}
 public synchronized CameraPathPoint removePoint(int i){if(i<0||i>=points.size())return null;revision++;return points.remove(i);}
 public synchronized void clearPoints(){if(!points.isEmpty()){points.clear();revision++;}}
 public String getId(){return id;}public synchronized String getName(){return name;}
 public synchronized List<CameraPathPoint> getPoints(){return Collections.unmodifiableList(new ArrayList<CameraPathPoint>(points));}
 public synchronized int getPointCount(){return points.size();}public synchronized long getRevision(){return revision;}
 public synchronized CameraPath copy(){CameraPath c=new CameraPath(id,name);c.points.addAll(points);c.revision=revision;return c;}
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}