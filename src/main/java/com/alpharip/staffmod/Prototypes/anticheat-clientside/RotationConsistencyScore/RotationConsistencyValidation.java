package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencyValidation {
 private final List<RotationConsistencyIssue> issues;
 public RotationConsistencyValidation(List<RotationConsistencyIssue> source){issues=Collections.unmodifiableList(new ArrayList<RotationConsistencyIssue>(source));}
 public List<RotationConsistencyIssue> getIssues(){return issues;}public boolean isValid(){return issues.isEmpty();}
}