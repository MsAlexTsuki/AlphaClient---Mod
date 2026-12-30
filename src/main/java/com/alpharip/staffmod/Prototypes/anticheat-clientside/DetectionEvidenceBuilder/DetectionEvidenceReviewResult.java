package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
/** Immutable evidence-review result. */
public final class DetectionEvidenceReviewResult {
 private final DetectionEvidenceReviewValidation validation; private final DetectionEvidenceReviewStatistics statistics; private final DetectionEvidenceTimeline timeline;
 public DetectionEvidenceReviewResult(DetectionEvidenceReviewValidation v,DetectionEvidenceReviewStatistics s,DetectionEvidenceTimeline t){validation=v;statistics=s;timeline=t;}
 public DetectionEvidenceReviewValidation getValidation(){return validation;} public DetectionEvidenceReviewStatistics getStatistics(){return statistics;}
 public DetectionEvidenceTimeline getTimeline(){return timeline;} public boolean isValid(){return validation!=null&&validation.isValid();}
}
