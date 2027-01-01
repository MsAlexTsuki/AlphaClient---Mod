package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathRegistry {
 private final Map<String,CameraPath> paths=new LinkedHashMap<String,CameraPath>();
 public synchronized boolean add(CameraPath p){if(p==null||paths.containsKey(p.getId()))return false;paths.put(p.getId(),p.copy());return true;}
 public synchronized CameraPath get(String id){CameraPath p=paths.get(id);return p==null?null:p.copy();}
 public synchronized boolean update(CameraPath p){if(p==null||!paths.containsKey(p.getId()))return false;paths.put(p.getId(),p.copy());return true;}
 public synchronized boolean remove(String id){return paths.remove(id)!=null;}
 public synchronized List<CameraPath> list(){List<CameraPath> r=new ArrayList<CameraPath>();for(CameraPath p:paths.values())r.add(p.copy());return Collections.unmodifiableList(r);}
 public synchronized int size(){return paths.size();}
}