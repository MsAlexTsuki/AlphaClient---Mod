package com.alpharip.staffmod.detectioncenter.ruleversioning;
/** Feature-specific domain algorithms for DetectionRuleVersioning: latest version and index checks. */
public final class RuleVersioningEngine {
 public String latest(java.util.List<String> versions){return versions==null||versions.isEmpty()?null:versions.get(versions.size()-1);}
public boolean exists(java.util.List<String> versions,int index){return versions!=null&&index>=0&&index<versions.size();}
}