package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationValidationResult {
 private final List<RotationValidationIssue> issues;
 public RotationValidationResult(List<RotationValidationIssue> values){issues=Collections.unmodifiableList(new ArrayList<RotationValidationIssue>(values));}
 public List<RotationValidationIssue> getIssues(){return issues;}public boolean isValid(){return issues.isEmpty();}
}