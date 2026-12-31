package com.alpharip.staffmod.detectioncenter.blacklist;
/** Feature-specific domain algorithms for DetectionBlacklist: normalized identifier matching. */
public final class BlacklistEngine {
 public boolean matches(String identifier,java.util.Set<String> configured){
 if(identifier==null||configured==null)return false;String target=identifier.trim();for(String value:configured)if(value!=null&&value.trim().equalsIgnoreCase(target))return true;return false;
}
}