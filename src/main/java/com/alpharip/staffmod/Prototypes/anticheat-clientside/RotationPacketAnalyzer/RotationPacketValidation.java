package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation diagnostics. */
public final class RotationPacketValidation {
 public static final class Issue {public final String code,message;public final int index;Issue(String c,String m,int i){code=c;message=m;index=i;}}
 private final List<Issue> issues;
 public RotationPacketValidation(List<Issue> values){issues=Collections.unmodifiableList(new ArrayList<Issue>(values));}
 public List<Issue> getIssues(){return issues;}public boolean isValid(){return issues.isEmpty();}
}