package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation outcome. */
public final class ClickConsistencyValidationResult {
 private final List<ClickConsistencyValidationIssue> issues;
 public ClickConsistencyValidationResult(List<ClickConsistencyValidationIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<ClickConsistencyValidationIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<ClickConsistencyValidationIssue> getIssues(){return issues;}
}
