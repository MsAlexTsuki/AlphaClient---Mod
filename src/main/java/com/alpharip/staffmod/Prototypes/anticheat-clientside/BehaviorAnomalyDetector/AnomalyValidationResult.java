package com.alpharip.staffmod.behavioranomalydetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable collection of validation issues. */
public final class AnomalyValidationResult{private final List<AnomalyValidationIssue> issues;public AnomalyValidationResult(List<AnomalyValidationIssue> i){issues=Collections.unmodifiableList(new ArrayList<AnomalyValidationIssue>(i));}public boolean isValid(){return issues.isEmpty();}public List<AnomalyValidationIssue> getIssues(){return issues;}}