package com.alpharip.staffmod.detectioncenter.rulerollback;
/** Feature-specific domain algorithms for DetectionRuleRollback: safe historical version selection. */
public final class RuleRollbackEngine {
 public String select(java.util.List<String> versions,int index){return versions==null||index<0||index>=versions.size()?null:versions.get(index);}
public int latestIndex(java.util.List<String> versions){return versions==null||versions.isEmpty()?-1:versions.size()-1;}
}