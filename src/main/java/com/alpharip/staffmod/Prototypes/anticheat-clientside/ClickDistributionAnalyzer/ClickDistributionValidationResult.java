package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation outcome. */
public final class ClickDistributionValidationResult {private final List<ClickDistributionValidationIssue>issues;public ClickDistributionValidationResult(List<ClickDistributionValidationIssue>i){issues=Collections.unmodifiableList(new ArrayList<ClickDistributionValidationIssue>(i));}public boolean isValid(){return issues.isEmpty();}public List<ClickDistributionValidationIssue>getIssues(){return issues;}}
