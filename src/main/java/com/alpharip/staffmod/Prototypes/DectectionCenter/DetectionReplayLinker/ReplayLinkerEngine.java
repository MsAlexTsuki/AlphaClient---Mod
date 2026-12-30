package com.alpharip.staffmod.detectioncenter.replaylinker;
/** Feature-specific domain algorithms for DetectionReplayLinker: replay reference resolution. */
public final class ReplayLinkerEngine {
 public String resolve(java.util.Map<String,String> links,String detectionId){return links==null||detectionId==null?null:links.get(detectionId.trim());}
}