package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementValidation {
 private final List<String> issues;public MovementValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}