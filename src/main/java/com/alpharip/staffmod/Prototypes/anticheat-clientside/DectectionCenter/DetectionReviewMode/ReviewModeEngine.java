package com.alpharip.staffmod.detectioncenter.reviewmode;
/** Feature-specific domain algorithms for DetectionReviewMode: read-only and reviewer-confirmation gates. */
public final class ReviewModeEngine {
 public boolean canEdit(DetectionReviewMode.Mode mode){return mode!=null&&mode!=DetectionReviewMode.Mode.READ_ONLY;}
public boolean canFinalize(DetectionReviewMode.Mode mode,boolean reviewerConfirmed){return mode!=null&&mode!=DetectionReviewMode.Mode.READ_ONLY&&reviewerConfirmed;}
}