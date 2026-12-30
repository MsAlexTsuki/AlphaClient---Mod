package com.alpharip.staffmod.detectioncenter.debugger;
/** Feature-specific domain algorithms for DetectionDebugger: breakpoint matching and watch snapshots. */
public final class DebuggerEngine {
 public boolean shouldBreak(String location,java.util.Set<String> breakpoints){
 if(location==null||breakpoints==null)return false;String key=location.trim();for(String b:breakpoints)if(b!=null&&b.trim().equals(key))return true;return false;
}
public java.util.Map<String,String> snapshotWatches(java.util.Map<String,String> watches){return java.util.Collections.unmodifiableMap(new java.util.LinkedHashMap<String,String>(watches==null?java.util.Collections.<String,String>emptyMap():watches));}
}