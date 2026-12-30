package com.alpharip.staffmod.detectioncenter.debugoverlay;
/** Feature-specific domain algorithms for DetectionDebugOverlay: overlay grouping by section. */
public final class DebugOverlayEngine {
 public java.util.Map<String,java.util.List<DebugOverlayRecord>> groupSections(java.util.List<DebugOverlayRecord> input){
 java.util.Map<String,java.util.List<DebugOverlayRecord>> grouped=new java.util.LinkedHashMap<String,java.util.List<DebugOverlayRecord>>();if(input!=null)for(DebugOverlayRecord r:input)if(r!=null){java.util.List<DebugOverlayRecord> list=grouped.get(r.getKind());if(list==null){list=new java.util.ArrayList<DebugOverlayRecord>();grouped.put(r.getKind(),list);}list.add(r);}
 java.util.Map<String,java.util.List<DebugOverlayRecord>> result=new java.util.LinkedHashMap<String,java.util.List<DebugOverlayRecord>>();for(java.util.Map.Entry<String,java.util.List<DebugOverlayRecord>> e:grouped.entrySet())result.put(e.getKey(),java.util.Collections.unmodifiableList(e.getValue()));return java.util.Collections.unmodifiableMap(result);
}
}