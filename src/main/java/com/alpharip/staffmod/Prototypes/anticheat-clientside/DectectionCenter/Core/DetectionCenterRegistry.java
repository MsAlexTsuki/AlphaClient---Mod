package com.alpharip.staffmod.detectioncenter.core;
import java.util.*;
public final class DetectionCenterRegistry {
 private final Map<String,DetectionCenterModule> modules=new LinkedHashMap<String,DetectionCenterModule>();
 public synchronized boolean register(DetectionCenterModule module){if(module==null||modules.containsKey(module.getDescriptor().getId()))return false;modules.put(module.getDescriptor().getId(),module);return true;}
 public synchronized DetectionCenterModule get(String id){return id==null?null:modules.get(id);}
 public synchronized List<DetectionCenterDescriptor> descriptors(){List<DetectionCenterDescriptor> out=new ArrayList<DetectionCenterDescriptor>();for(DetectionCenterModule m:modules.values())out.add(m.getDescriptor());return Collections.unmodifiableList(out);}
 public DetectionCenterValidationResult publish(String id,String type,String payload,long timestamp){DetectionCenterModule m=get(id);return m==null?DetectionCenterValidationResult.rejected("Unknown module: "+id):m.publish(type,payload,timestamp);}
}