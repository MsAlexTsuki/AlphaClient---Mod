package com.alpharip.staffmod.detectioncenter.rulepreview;
/** Feature-specific domain algorithms for DetectionRulePreview: added/removed line-set comparison. */
public final class RulePreviewEngine {
 public static final class Diff {public final java.util.List<String> added,removed;private Diff(java.util.List<String>a,java.util.List<String>r){added=java.util.Collections.unmodifiableList(a);removed=java.util.Collections.unmodifiableList(r);}}
public Diff diff(java.util.List<String> before,java.util.List<String> after){
 java.util.Set<String> a=new java.util.LinkedHashSet<String>(before==null?java.util.Collections.<String>emptyList():before),b=new java.util.LinkedHashSet<String>(after==null?java.util.Collections.<String>emptyList():after);
 java.util.List<String> added=new java.util.ArrayList<String>(),removed=new java.util.ArrayList<String>();for(String s:b)if(!a.contains(s))added.add(s);for(String s:a)if(!b.contains(s))removed.add(s);return new Diff(added,removed);
}
}