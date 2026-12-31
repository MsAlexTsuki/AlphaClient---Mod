package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation diagnostics for a scalar observation sequence. */
public final class StrafePatternValidation {
 public static final class Issue {private final String code,message;private final int index;Issue(String c,String m,int i){code=c;message=m;index=i;}public String getCode(){return code;}public String getMessage(){return message;}public int getIndex(){return index;}}
 private final List<Issue> issues;
 public StrafePatternValidation(List<Issue> source){issues=Collections.unmodifiableList(new ArrayList<Issue>(source));}
 public List<Issue> getIssues(){return issues;}public boolean isValid(){return issues.isEmpty();}
}