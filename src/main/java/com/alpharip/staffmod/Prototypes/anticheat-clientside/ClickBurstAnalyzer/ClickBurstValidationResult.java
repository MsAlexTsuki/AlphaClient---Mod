package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable validation report. */
public final class ClickBurstValidationResult {
 private final List<ClickBurstValidationIssue> issues;
 public ClickBurstValidationResult(List<ClickBurstValidationIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<ClickBurstValidationIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();} public List<ClickBurstValidationIssue> getIssues(){return issues;}
}
