package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation state and indexed diagnostics. */
public final class SlimeMovementValidation {
 public static final class Issue {public final String code,message;public final int index;Issue(String c,String m,int i){code=c;message=m;index=i;}}
 private final List<Issue> issues;
 public SlimeMovementValidation(List<Issue> issues){this.issues=Collections.unmodifiableList(new ArrayList<Issue>(issues));}
 public List<Issue> getIssues(){return issues;}public boolean isValid(){return issues.isEmpty();}
}