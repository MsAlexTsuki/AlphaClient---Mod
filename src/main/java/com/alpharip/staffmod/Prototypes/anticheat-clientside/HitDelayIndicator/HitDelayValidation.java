package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class HitDelayValidation {
 private final List<String> issues;
 public HitDelayValidation(List<String> issues){this.issues=Collections.unmodifiableList(issues==null?new ArrayList<String>():new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();} public List<String> getIssues(){return issues;}
}