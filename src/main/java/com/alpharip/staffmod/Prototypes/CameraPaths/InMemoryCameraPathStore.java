package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class InMemoryCameraPathStore implements CameraPathStore {
 private final Map<String,CameraPath> paths=new LinkedHashMap<String,CameraPath>();
 public synchronized void save(CameraPath p){if(p==null)throw new IllegalArgumentException("Path required.");paths.put(p.getId(),p.copy());}
 public synchronized CameraPath find(String id){CameraPath p=paths.get(id);return p==null?null:p.copy();}
 public synchronized List<CameraPath> list(){List<CameraPath> r=new ArrayList<CameraPath>();for(CameraPath p:paths.values())r.add(p.copy());return Collections.unmodifiableList(r);}
 public synchronized boolean delete(String id){return paths.remove(id)!=null;}
}