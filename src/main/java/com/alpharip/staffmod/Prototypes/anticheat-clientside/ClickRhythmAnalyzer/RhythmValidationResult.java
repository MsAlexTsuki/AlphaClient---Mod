package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Immutable validation result. */
public final class RhythmValidationResult {
 private final List<RhythmValidationIssue> issues;
 public RhythmValidationResult(List<RhythmValidationIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<RhythmValidationIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();} public List<RhythmValidationIssue> getIssues(){return issues;}
}
