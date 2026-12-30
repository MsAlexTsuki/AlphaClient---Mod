package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;
/** Small in-memory registry of named profiles; names are unique and insertion ordered. */
public final class DetectionSensitivityProfileSet {
 private final Map<String,DetectionSensitivityProfile> profiles=new LinkedHashMap<String,DetectionSensitivityProfile>();
 public synchronized void put(DetectionSensitivityProfile profile){
  if(profile==null)throw new IllegalArgumentException("profile is required");
  profiles.put(profile.getName(),profile);
 }
 public synchronized DetectionSensitivityProfile get(String name){return profiles.get(name);}
 public synchronized boolean remove(String name){return profiles.remove(name)!=null;}
 public synchronized List<DetectionSensitivityProfile> list(){return Collections.unmodifiableList(new ArrayList<DetectionSensitivityProfile>(profiles.values()));}
 public synchronized void clear(){profiles.clear();}
}
