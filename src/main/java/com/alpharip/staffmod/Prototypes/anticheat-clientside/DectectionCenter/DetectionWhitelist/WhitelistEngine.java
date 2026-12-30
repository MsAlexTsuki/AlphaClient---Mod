package com.alpharip.staffmod.detectioncenter.whitelist;
/** Feature-specific domain algorithms for DetectionWhitelist: normalized trusted-identifier matching. */
public final class WhitelistEngine {
 public boolean isTrusted(String identifier,java.util.Set<String> trusted){
 if(identifier==null||trusted==null)return false;String target=identifier.trim();for(String value:trusted)if(value!=null&&value.trim().equalsIgnoreCase(target))return true;return false;
}
}