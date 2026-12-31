package com.alpharip.staffmod.detectioncenter.ignorelist;
/** Feature-specific domain algorithms for DetectionIgnoreList: normalized ignore matching. */
public final class IgnoreListEngine {
 public boolean shouldIgnore(String identifier,java.util.Set<String> ignored){
 if(identifier==null||ignored==null)return false;for(String value:ignored)if(value!=null&&value.trim().equalsIgnoreCase(identifier.trim()))return true;return false;
}
}