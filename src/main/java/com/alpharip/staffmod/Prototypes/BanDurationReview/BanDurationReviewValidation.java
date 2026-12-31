package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class BanDurationReviewValidation {
 private final List<BanDurationReviewIssue> issues;
 public BanDurationReviewValidation(List<BanDurationReviewIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<BanDurationReviewIssue>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<BanDurationReviewIssue> getIssues(){return issues;}
}
