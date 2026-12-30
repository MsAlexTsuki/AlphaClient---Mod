package com.alpharip.staffmod.detectioncenter.ruleprofiles;
/** Feature-specific domain algorithms for DetectionRuleProfiles: ordered inherited/local rule merging. */
public final class RuleProfilesEngine {
 public java.util.List<String> merge(java.util.List<String> inherited,java.util.List<String> local){
 java.util.LinkedHashSet<String> merged=new java.util.LinkedHashSet<String>();if(inherited!=null)merged.addAll(inherited);if(local!=null)merged.addAll(local);return java.util.Collections.unmodifiableList(new java.util.ArrayList<String>(merged));
}
}