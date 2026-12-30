package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
/** Limits and optional field requirements for evidence review. */
public final class DetectionEvidenceReviewSettings {
 private final int maximumItems; private final boolean requireCategory; private final boolean requireDescription;
 public DetectionEvidenceReviewSettings(int maximumItems,boolean requireCategory,boolean requireDescription){this.maximumItems=maximumItems;this.requireCategory=requireCategory;this.requireDescription=requireDescription;}
 public static DetectionEvidenceReviewSettings defaults(){return new DetectionEvidenceReviewSettings(10000,false,false);}
 public int getMaximumItems(){return maximumItems;} public boolean isRequireCategory(){return requireCategory;} public boolean isRequireDescription(){return requireDescription;}
}
