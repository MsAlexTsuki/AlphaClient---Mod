package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation findings. */
public final class KillStreakValidationResult {
 private final List<KillStreakValidationIssue> issues;
 public KillStreakValidationResult(List<KillStreakValidationIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<KillStreakValidationIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<KillStreakValidationIssue> getIssues(){return issues;}
}
