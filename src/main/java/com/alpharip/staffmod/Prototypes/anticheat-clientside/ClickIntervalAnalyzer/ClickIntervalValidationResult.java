package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ClickIntervalValidationResult {
 private final List<ClickIntervalValidationIssue> issues;
 public ClickIntervalValidationResult(List<ClickIntervalValidationIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<ClickIntervalValidationIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();} public List<ClickIntervalValidationIssue> getIssues(){return issues;}
}