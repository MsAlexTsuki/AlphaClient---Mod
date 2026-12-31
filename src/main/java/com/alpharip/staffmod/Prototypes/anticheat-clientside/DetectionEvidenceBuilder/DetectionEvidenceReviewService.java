package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
/** Service facade operating on defensive builder snapshots. */
public final class DetectionEvidenceReviewService {
 private final DetectionEvidenceReviewAnalyzer analyzer=new DetectionEvidenceReviewAnalyzer();
 public DetectionEvidenceReviewResult review(DetectionEvidenceBuilder builder,DetectionEvidenceReviewSettings settings){return analyzer.analyze(builder==null?null:builder.getEvidence(),settings);}
}
