package com.alpharip.staffmod.detectioncenter.profiles;
/** Feature-specific domain algorithms for DetectionProfiles: configuration profile diffing. */
public final class ProfilesEngine {
 public java.util.Map<String,String> diff(java.util.Map<String,String> before,java.util.Map<String,String> after){
 java.util.Set<String> keys=new java.util.TreeSet<String>();if(before!=null)keys.addAll(before.keySet());if(after!=null)keys.addAll(after.keySet());java.util.Map<String,String> changes=new java.util.LinkedHashMap<String,String>();
 for(String key:keys){String a=before==null?null:before.get(key),b=after==null?null:after.get(key);if(a==null?b!=null:!a.equals(b))changes.put(key,b==null?"<removed>":b);}return java.util.Collections.unmodifiableMap(changes);
}
}